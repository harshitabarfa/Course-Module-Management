package com.example.demo.exception;

public class ModuleNotFoundException extends RuntimeException {
	public ModuleNotFoundException(String msg) {
		super(msg);
	}
}
