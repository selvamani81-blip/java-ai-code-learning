package com.example.demo;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Service
public class AsyncService {

    @Async
    public CompletableFuture<String> asyncMethod() {
        try {
            // Simulating a long-running process
        	System.out.println("AsyncService--"+Thread.currentThread().getName());
            TimeUnit.SECONDS.sleep(6);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return CompletableFuture.completedFuture("Async Response!");
    }
}
