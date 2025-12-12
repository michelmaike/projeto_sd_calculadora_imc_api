package com.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidHeightException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidHeightException(String message) {
        super(message);
    }
}
