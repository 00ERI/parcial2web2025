package com.parcial2web.models;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "validacion")
public class ValidacionModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 50, nullable = false)
    private String email;

    @Column(length = 10, nullable = false)
    private String documento;

    @Column(nullable = false)
    private LocalDateTime fecha; // Para registrar la hora de creación y gestionar el vencimiento

    // Estado puede ser 'Pendiente' o 'Validada'
    @Column(length = 20, nullable = false)
    private String estado;

    @Column(length = 100, nullable = false, unique = true)
    private String token; // Único

    @Column(length = 10, nullable = false, unique = true)
    private String codigo; // Único

