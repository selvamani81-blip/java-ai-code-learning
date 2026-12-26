package com.example.demo;

import java.net.URI;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	private final Map<Integer, Employee> employees = new ConcurrentHashMap<>();
	private final AtomicInteger nextId = new AtomicInteger();

	@GetMapping
	public List<Employee> findAll() {
		return employees.values().stream().sorted(Comparator.comparingInt(Employee::getEmpId)).toList();
		
		
	}

	@GetMapping("/{id}")
	public Employee findById(@PathVariable int id) {
		Employee employee = employees.get(id);
		if (employee == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
		return employee;
	}

	@PostMapping
	public ResponseEntity<Employee> create(@RequestBody Employee employee) {
		validate(employee);
		employee.setEmpId(nextId.incrementAndGet());
		employees.put(employee.getEmpId(), employee);
		return ResponseEntity.created(URI.create("/api/employees/" + employee.getEmpId())).body(employee);
	}

	@PutMapping("/{id}")
	public Employee update(@PathVariable int id, @RequestBody Employee employee) {
		validate(employee);
		employee.setEmpId(id);
		if (employees.replace(id, employee) == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
		return employee;
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable int id) {
		if (employees.remove(id) == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}

	private void validate(Employee employee) {
		if (employee.getName() == null || employee.getName().isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name is required");
		}
		if (employee.getAge() < 0 || employee.getSalary() < 0) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "age and salary must not be negative");
		}
	}
}
