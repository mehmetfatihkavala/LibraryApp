package com.turkcell.LibraryApp.core.exception.detail;

public class ExceptionDetails
{
    private String message;

    public ExceptionDetails(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
