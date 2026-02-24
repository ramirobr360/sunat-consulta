package com.demo.sunat.exception;

import com.demo.sunat.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(InvalidRucException.class)
    public ErrorResponse invalidRuc(InvalidRucException ex) {
        return new ErrorResponse(ex.getMessage());
    }

    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    @ExceptionHandler(SunatProviderException.class)
    public ErrorResponse providerError(SunatProviderException ex) {
        return new ErrorResponse(ex.getMessage());
    }

    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    @ExceptionHandler(ProviderUnauthorizedException.class)
    public ErrorResponse providerUnauthorized(ProviderUnauthorizedException ex) {
        return new ErrorResponse(ex.getMessage());
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public ErrorResponse generic(Exception ex) {
        return new ErrorResponse("Proveedor no disponible");
    }
}