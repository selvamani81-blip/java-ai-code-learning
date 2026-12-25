package com.example.demo;
import java.math.BigDecimal;

public class GenericCalculator {
	
	public static <T extends Number> BigDecimal square(T value) {
		BigDecimal bigValue = new BigDecimal(value.toString());
		return bigValue.multiply(bigValue); // Square the value
	}

	public static void main(String[] args) {
		System.out.println(square(5)); // Integer
		System.out.println(square(3.2)); // Double
		System.out.println(square(new BigDecimal("4"))); // BigDecimal
	}
}
