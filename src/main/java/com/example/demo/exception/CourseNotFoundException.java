package com.example.demo.exception;

public class CourseNotFoundException extends RuntimeException {
	public CourseNotFoundException(String msg) {
		super(msg);
	}
}
