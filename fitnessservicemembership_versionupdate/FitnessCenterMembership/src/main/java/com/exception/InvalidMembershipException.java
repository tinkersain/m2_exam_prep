package com.exception;

public class InvalidMembershipException extends RuntimeException  {

	public InvalidMembershipException() {
		super();
	}

	public InvalidMembershipException(String message) {
		super(message);
	}
}
