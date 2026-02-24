package com.demo.sunat.config;

import com.demo.sunat.client.DecolectaErrorDecoder;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ObjectMapper;

@Configuration
public class FeignErrorConfig {
    @Bean
    ErrorDecoder errorDecoder(ObjectMapper objectMapper) {
        return new DecolectaErrorDecoder(objectMapper);
    }
}