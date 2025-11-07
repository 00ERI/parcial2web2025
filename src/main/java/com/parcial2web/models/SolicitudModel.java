package com.parcial2web.models;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.math.BigDecimal;

@Entity
@Table(name = "solicitud")
public class SolicitudModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "solicitante_id", nullable = false)
    private Persona solicitante; // Relación con Persona (solicitante)

    @ManyToOne
    @JoinColumn(name = "codeudor_id")
    private Persona codeudor; // Relación con Persona (codeudor)

    // Tipo NUMERIC(10, 0)
    @Column(nullable = false, precision = 10, scale = 0)
    private BigDecimal valor;

    @ManyToOne
    @JoinColumn(name = "estado_id", nullable = false)
    private Estado estado; // Relación con Estado

    @Column(columnDefinition = "TEXT")
    private String observacion;

    @Column(name = "codigo_radicado", length = 10, nullable = false, unique = true)
    private String codigoRadicado;

}
