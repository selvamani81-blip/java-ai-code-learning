package com.example.demo;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
	public String processPayment(User user) {
		System.out.println("Processing payment for account: " + user.getName() + " of amount: " + user.getEmail());
		return "Payment Successful!";
	}
}
