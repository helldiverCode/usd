package com.example.demo.exception;

public class AccountRequestException extends RuntimeException {

	public AccountRequestException(String message) {
		super(message);
	}

	public AccountRequestException(String message, Throwable cause) {
		super(message, cause);
	}
}


