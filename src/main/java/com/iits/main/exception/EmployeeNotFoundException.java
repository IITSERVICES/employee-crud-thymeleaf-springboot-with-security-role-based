package com.iits.main.exception;

public class EmployeeNotFoundException extends RuntimeException {

 
	private static final long serialVersionUID = 1083202396116343560L;

	public EmployeeNotFoundException() {
		super();
	}
	
	public EmployeeNotFoundException(String msg) {
		super(msg);
	}
}
