package com.turkcell.LibraryApp.core.exception.detail;

import java.util.List;

import org.springframework.validation.ObjectError;

public class ValidationExceptionDetails
{
    private String message;
    private List<ObjectError> errors;

    public ValidationExceptionDetails(String message, List<ObjectError> errors) {
        this.message = message;
        this.errors = errors;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<ObjectError> getErrors() {
        return errors;
    }

    public void setErrors(List<ObjectError> errors) {
        this.errors = errors;
    }
}
