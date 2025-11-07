package com.parcial2web.models;
import jakarta.persistence.*;

@Entity
@Table(name = "estado")
public class EstadoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Hay 4 estados: Solicitud, Aprobada, Rechazada, Finalizada
    @Column(length = 20, nullable = false)
    private String descripcion;

    // Se omiten constructores, getters y setters para brevedad
}
}
