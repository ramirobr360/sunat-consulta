package com.demo.sunat.service;

import com.demo.sunat.client.DecolectaSunatClient;
import com.demo.sunat.dto.CompanyResponse;
import com.demo.sunat.dto.ConsultaResponse;
import com.demo.sunat.dto.SunatRucResponse;
import com.demo.sunat.entity.Company;
import com.demo.sunat.entity.Consulta;
import com.demo.sunat.enums.ResultadoConsulta;
import com.demo.sunat.exception.InvalidRucException;
import com.demo.sunat.exception.SunatProviderException;
import com.demo.sunat.mapper.SunatMapper;
import com.demo.sunat.repository.CompanyRepository;
import com.demo.sunat.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SunatService {

    private final DecolectaSunatClient client;
    private final CompanyRepository companyRepository;
    private final ConsultaRepository consultaRepository;

    @Value("${decolecta.token}")
    private String token;

    public SunatService(DecolectaSunatClient client,
                        CompanyRepository companyRepository,
                        ConsultaRepository consultaRepository) {
        this.client = client;
        this.companyRepository = companyRepository;
        this.consultaRepository = consultaRepository;
    }

    @Transactional
    public CompanyResponse consultarYGuardar(String ruc) {
        if (ruc == null || !ruc.matches("\\d{11}")) {
            throw new InvalidRucException("RUC debe tener exactamente 11 dígitos");
        }

        try {
            String auth = "Bearer " + token;
            SunatRucResponse dto = client.consultarRuc(ruc, auth);

            Company company = companyRepository.findByRuc(ruc).orElseGet(Company::new);
            SunatMapper.fillCompanyFromProvider(company, dto);
            Company saved = companyRepository.save(company);

            Consulta consulta = new Consulta();
            consulta.setRucConsultado(ruc);
            consulta.setResultado(ResultadoConsulta.SUCCESS);
            consulta.setCompany(saved);
            consultaRepository.save(consulta);

            List<ConsultaResponse> historial = consultaRepository
                    .findByRucConsultadoOrderByCreatedAtDesc(ruc)
                    .stream()
                    .map(c -> new ConsultaResponse(
                            c.getId(),
                            c.getRucConsultado(),
                            c.getResultado(),
                            c.getMensajeError(),
                            c.getProviderStatusCode(),
                            c.getCreatedAt()
                    ))
                    .toList();

            return new CompanyResponse(
                    saved.getId(),
                    saved.getRuc(),
                    saved.getRazonSocial(),
                    saved.getEstado(),
                    saved.getCondicion(),
                    saved.getDireccion(),
                    saved.getUbigeo(),
                    saved.getDepartamento(),
                    saved.getProvincia(),
                    saved.getDistrito(),
                    saved.isEsAgenteRetencion(),
                    saved.isEsBuenContribuyente(),
                    saved.getCreatedAt(),
                    historial
            );

        } catch (SunatProviderException ex) {
            Consulta consulta = new Consulta();
            consulta.setRucConsultado(ruc);
            consulta.setResultado(ResultadoConsulta.ERROR);
            consulta.setMensajeError(ex.getMessage());
            consulta.setProviderStatusCode(ex.getProviderStatus());
            consultaRepository.save(consulta);
            throw ex;
        }
    }

    @Transactional(readOnly = true)
    public List<ConsultaResponse> historial(String ruc) {
        if (ruc == null || !ruc.matches("\\d{11}")) {
            throw new InvalidRucException("RUC debe tener exactamente 11 dígitos");
        }
        return consultaRepository.findByRucConsultadoOrderByCreatedAtDesc(ruc)
                .stream()
                .map(c -> new ConsultaResponse(
                        c.getId(),
                        c.getRucConsultado(),
                        c.getResultado(),
                        c.getMensajeError(),
                        c.getProviderStatusCode(),
                        c.getCreatedAt()
                ))
                .toList();
    }
}
