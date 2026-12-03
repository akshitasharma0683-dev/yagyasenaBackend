package com.yagyasena.exeptionHandler;

public class AccessDeniedException extends RuntimeException {
    public AccessDeniedException(String message){
    super(message);
}
}
