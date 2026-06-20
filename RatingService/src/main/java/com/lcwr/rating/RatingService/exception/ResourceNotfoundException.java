package com.lcwr.rating.RatingService.exception;

public class ResourceNotfoundException extends RuntimeException{

    public ResourceNotfoundException() {
        super("resource not found on the server!!");
    }

    public ResourceNotfoundException(String message) {
        super(message);
    }
}
