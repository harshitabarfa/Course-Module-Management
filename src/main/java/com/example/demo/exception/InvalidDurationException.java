package com.example.demo.exception;

public class InvalidDurationException extends RuntimeException {
	public InvalidDurationException(String msg) {
		super(msg);
	}
}
