package com.prudhvi.ehrestapi.exception;

public class StudentNotFoundException extends RuntimeException {
	public StudentNotFoundException() {

	}

	public StudentNotFoundException(String msg) {
		super(msg);
	}
}
