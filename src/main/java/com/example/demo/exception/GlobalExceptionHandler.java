package com.example.demo.exception;

import com.example.demo.dto.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(AccountRequestException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ApiError handleAccountRequestException(AccountRequestException ex) {
		return new ApiError(ex.getMessage());
	}
}


