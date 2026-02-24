package com.demo.sunat.client;

import com.demo.sunat.dto.ProviderErrorResponse;
import com.demo.sunat.exception.ProviderUnauthorizedException;
import com.demo.sunat.exception.SunatProviderException;
import feign.Response;
import feign.codec.ErrorDecoder;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class DecolectaErrorDecoder implements ErrorDecoder {

    private final ObjectMapper objectMapper;
    private final ErrorDecoder defaultDecoder = new Default();

    public DecolectaErrorDecoder(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public Exception decode(String methodKey, Response response) {
        String message = null;

        try {
            if (response.body() != null) {
                try (InputStream is = response.body().asInputStream()) {
                    byte[] bytes = is.readAllBytes();
                    String raw = new String(bytes, StandardCharsets.UTF_8);

                    // si viene {"message":"..."}
                    ProviderErrorResponse err = objectMapper.readValue(raw, ProviderErrorResponse.class);
                    message = err.message();
                }
            }
        } catch (Exception ignored) {}

        int status = response.status();

        if (status == 401) {
            return new ProviderUnauthorizedException("Token inválido o expirado");
        }
        if (status >= 500) {
            return new SunatProviderException("Proveedor SUNAT caído (5xx)");
        }
        if (message != null && !message.isBlank()) {
            return new SunatProviderException(message, status);
        }
        return defaultDecoder.decode(methodKey, response);
    }
}