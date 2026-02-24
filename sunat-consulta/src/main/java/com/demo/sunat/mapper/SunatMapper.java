package com.demo.sunat.mapper;

import com.demo.sunat.dto.SunatRucResponse;
import com.demo.sunat.entity.Company;
import com.demo.sunat.enums.CondicionDomicilio;
import com.demo.sunat.enums.EstadoContribuyente;

public class SunatMapper {

    public static EstadoContribuyente mapEstado(String estado) {
        if (estado == null) return EstadoContribuyente.DESCONOCIDO;
        String e = estado.trim().toUpperCase();
        return switch (e) {
            case "ACTIVO" -> EstadoContribuyente.ACTIVO;
            case "BAJA" -> EstadoContribuyente.BAJA;
            case "SUSPENDIDO" -> EstadoContribuyente.SUSPENDIDO;
            default -> EstadoContribuyente.DESCONOCIDO;
        };
    }

    public static CondicionDomicilio mapCondicion(String condicion) {
        if (condicion == null) return CondicionDomicilio.DESCONOCIDO;
        String c = condicion.trim().toUpperCase().replace(" ", "_");
        return switch (c) {
            case "HABIDO" -> CondicionDomicilio.HABIDO;
            case "NO_HABIDO" -> CondicionDomicilio.NO_HABIDO;
            case "PENDIENTE" -> CondicionDomicilio.PENDIENTE;
            default -> CondicionDomicilio.DESCONOCIDO;
        };
    }

    public static void fillCompanyFromProvider(Company company, SunatRucResponse dto) {
        company.setRuc(dto.numero_documento());
        company.setRazonSocial(dto.razon_social());
        company.setEstado(mapEstado(dto.estado()));
        company.setCondicion(mapCondicion(dto.condicion()));
        company.setDireccion(dto.direccion());
        company.setUbigeo(dto.ubigeo());
        company.setDepartamento(dto.departamento());
        company.setProvincia(dto.provincia());
        company.setDistrito(dto.distrito());
        company.setEsAgenteRetencion(dto.es_agente_retencion());
        company.setEsBuenContribuyente(dto.es_buen_contribuyente());
    }
}