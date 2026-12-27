package com.example.demo;

import java.util.List;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

	private final JdbcClient jdbcClient;

	public StudentRepository(JdbcClient jdbcClient) {
		this.jdbcClient = jdbcClient;
	}

	public List<Student> findAll() {
		return jdbcClient.sql("SELECT id, name, email, course FROM students ORDER BY id")
				.query(Student.class)
				.list();
	}
}
