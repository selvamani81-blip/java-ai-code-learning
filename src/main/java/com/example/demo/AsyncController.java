package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.task.TaskRejectedException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class AsyncController {

	@Autowired
	private AsyncService asyncService;

	@GetMapping("/async-response")
	public CompletableFuture<String> getAsyncResponse() {
		System.out.println("AsyncController--"+Thread.currentThread().getName());
		return asyncService.asyncMethod();
	}
	
	@GetMapping("/welcome")
	public String welcome() {
		return "Welcome this endpoint is not secure";
	}

	@ExceptionHandler(TaskRejectedException.class)
	@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
	public String handleOverload() {
		return "Server busy, please retry later";
	}
}
