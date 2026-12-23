package com.breno.nebulabroker.exception;

public class BrapiException extends RuntimeException {

    public BrapiException(String message){
        super(message);
    }

    public BrapiException(String message, Throwable cause){
        super(message, cause);
    }

}
