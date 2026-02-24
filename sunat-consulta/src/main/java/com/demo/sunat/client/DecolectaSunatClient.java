package com.demo.sunat.client;

import com.demo.sunat.dto.SunatRucResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "decolectaSunatClient",
        url = "${decolecta.base-url}",
        configuration = com.demo.sunat.config.FeignErrorConfig.class
)
public interface DecolectaSunatClient {

    @GetMapping("/v1/sunat/ruc")
    SunatRucResponse consultarRuc(
            @RequestParam("numero") String numero,
            @RequestHeader("Authorization") String authorization
    );
}