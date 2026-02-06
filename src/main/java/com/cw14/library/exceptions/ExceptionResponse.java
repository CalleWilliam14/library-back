package com.cw14.library.exceptions;

import java.util.Date;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExceptionResponse<T> {
    private Date timestamp;
    private int status;
    private String error;
    private T message;

    public ExceptionResponse(HttpStatus httpStatus, T message) {
        this.timestamp = new Date();
        this.status = httpStatus.value();
        this.error = httpStatus.getReasonPhrase();
        this.message = message;
    }
}
