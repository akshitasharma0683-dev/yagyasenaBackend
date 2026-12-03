package com.yagyasena.exeptionHandler;

public class JourneyAlreadyActiveException extends RuntimeException{
    public JourneyAlreadyActiveException(String message){
        super(message);
    }
}
