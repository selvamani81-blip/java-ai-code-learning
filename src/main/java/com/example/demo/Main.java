package com.example.demo;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Sample Employee List
        List<Employee> employees = Arrays.asList(
            new Employee(101, "John Doe", 30, "Male", "IT", 2015, 75000.00),
            new Employee(102, "Jane Smith", 28, "Female", "HR", 2018, 65000.00),
            new Employee(103, "Peter Johnson", 35, "Male", "IT", 2012, 85000.00),
            new Employee(104, "Emily Davis", 40, "Female", "Finance", 2010, 90000.00),
            new Employee(105, "Michael Brown", 45, "Male", "HR", 2008, 70000.00)
        );

        // Group employees by department
        Map<String, List<Employee>> employeesByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,                 // Group by department
                        TreeMap::new,                            // Sort departments (natural order)
                        Collectors.toList()                     // Collect employees in a list
                ));
        
        System.out.println(employeesByDept);

        // Print grouped employees
        employeesByDept.forEach((department, empList) -> {
            System.out.println("Department: " + department);
            empList.forEach(System.out::println);
            System.out.println();
        });
    }
}
