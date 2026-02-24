package com.demo.sunat.exception;

public class ProviderUnauthorizedException extends RuntimeException {
    public ProviderUnauthorizedException(String message) {
        super(message);
    }
}
