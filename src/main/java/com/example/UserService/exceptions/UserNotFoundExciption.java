package com.example.UserService.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class UserNotFoundExciption extends RuntimeException {
	public UserNotFoundExciption(String message) {
		super(message);
	}
}
