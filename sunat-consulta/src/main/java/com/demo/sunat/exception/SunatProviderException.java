package com.demo.sunat.exception;

public class SunatProviderException extends RuntimeException {

    private final Integer providerStatus;

    public SunatProviderException(String message) {
        super(message);
        this.providerStatus = null;
    }

    public SunatProviderException(String message, Integer providerStatus) {
        super(message);
        this.providerStatus = providerStatus;
    }

    public Integer getProviderStatus() {
        return providerStatus;
    }
}