package com.demo.sunat.entity;

import com.demo.sunat.enums.CondicionDomicilio;
import com.demo.sunat.enums.EstadoContribuyente;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "company",
        uniqueConstraints = @UniqueConstraint(name = "uk_company_ruc", columnNames = "ruc")
)
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 11)
    private String ruc;

    @Column(nullable = false)
    private String razonSocial;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoContribuyente estado;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CondicionDomicilio condicion;

    private String direccion;
    private String ubigeo;
    private String departamento;
    private String provincia;
    private String distrito;

    @Column(nullable = false)
    private boolean esAgenteRetencion;

    @Column(nullable = false)
    private boolean esBuenContribuyente;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<Consulta> consultas = new ArrayList<>();

    // getters/setters
    public Long getId() { return id; }

    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public EstadoContribuyente getEstado() { return estado; }
    public void setEstado(EstadoContribuyente estado) { this.estado = estado; }

    public CondicionDomicilio getCondicion() { return condicion; }
    public void setCondicion(CondicionDomicilio condicion) { this.condicion = condicion; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getUbigeo() { return ubigeo; }
    public void setUbigeo(String ubigeo) { this.ubigeo = ubigeo; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getDistrito() { return distrito; }
    public void setDistrito(String distrito) { this.distrito = distrito; }

    public boolean isEsAgenteRetencion() { return esAgenteRetencion; }
    public void setEsAgenteRetencion(boolean esAgenteRetencion) { this.esAgenteRetencion = esAgenteRetencion; }

    public boolean isEsBuenContribuyente() { return esBuenContribuyente; }
    public void setEsBuenContribuyente(boolean esBuenContribuyente) { this.esBuenContribuyente = esBuenContribuyente; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public List<Consulta> getConsultas() { return consultas; }
    public void setConsultas(List<Consulta> consultas) { this.consultas = consultas; }
}
