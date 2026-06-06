package com.xiaoxin.day4.exception;

public class VisaValidationException extends RuntimeException {

    private final String errorCode;

    public VisaValidationException(String errorCode, String message){
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
