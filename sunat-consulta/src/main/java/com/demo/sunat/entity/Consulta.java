package com.demo.sunat.entity;

import com.demo.sunat.enums.ResultadoConsulta;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "consulta")
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 11)
    private String rucConsultado;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ResultadoConsulta resultado;

    @Column(nullable = true)
    private String mensajeError;

    @Column(nullable = true)
    private Integer providerStatusCode;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(optional = true)
    @JoinColumn(name = "company_id", foreignKey = @ForeignKey(name = "fk_consulta_company"))
    private Company company;

    // getters/setters
    public Long getId() { return id; }

    public String getRucConsultado() { return rucConsultado; }
    public void setRucConsultado(String rucConsultado) { this.rucConsultado = rucConsultado; }

    public ResultadoConsulta getResultado() { return resultado; }
    public void setResultado(ResultadoConsulta resultado) { this.resultado = resultado; }

    public String getMensajeError() { return mensajeError; }
    public void setMensajeError(String mensajeError) { this.mensajeError = mensajeError; }

    public Integer getProviderStatusCode() { return providerStatusCode; }
    public void setProviderStatusCode(Integer providerStatusCode) { this.providerStatusCode = providerStatusCode; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
}
