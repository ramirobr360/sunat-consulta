package com.demo.sunat.dto;

public record SunatRucResponse(
        String razon_social,
        String numero_documento,
        String estado,
        String condicion,
        String direccion,
        String ubigeo,
        String distrito,
        String provincia,
        String departamento,
        boolean es_agente_retencion,
        boolean es_buen_contribuyente
) {}