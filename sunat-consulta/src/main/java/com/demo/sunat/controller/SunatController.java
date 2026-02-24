package com.demo.sunat.controller;

import com.demo.sunat.dto.CompanyResponse;
import com.demo.sunat.dto.ConsultaResponse;
import com.demo.sunat.service.SunatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sunat")
public class SunatController {

    private final SunatService service;

    public SunatController(SunatService service) {
        this.service = service;
    }

    @GetMapping("/ruc/{ruc}")
    public CompanyResponse consultar(@PathVariable String ruc) {
        return service.consultarYGuardar(ruc);
    }

    @GetMapping("/ruc/{ruc}/consultas")
    public List<ConsultaResponse> historial(@PathVariable String ruc) {
        return service.historial(ruc);
    }
}
