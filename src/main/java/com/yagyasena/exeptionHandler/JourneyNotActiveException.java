package com.yagyasena.exeptionHandler;

public class JourneyNotActiveException extends RuntimeException {
    public JourneyNotActiveException(String message){
        super(message);
    }
}
