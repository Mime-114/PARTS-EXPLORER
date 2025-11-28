package com.example.buscadorBackend.model;

import jakarta.persistence.*;


@Entity
@Table(name = "diagramas")
public class Diagrama {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(length = 255)
    private String descripcion;

    // Imagen del diagrama en base64 (puede ser opcional)
    @Lob
    @Column(name = "imagen_base64", columnDefinition = "TEXT")
    private String imagenBase64;

    public Diagrama() {
    }

    public Diagrama(Long id, String nombre, String descripcion, String imagenBase64) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagenBase64 = imagenBase64;
    }

    // ===== Getters y Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getImagenBase64() {
        return imagenBase64;
    }

    public void setImagenBase64(String imagenBase64) {
        this.imagenBase64 = imagenBase64;
    }
}

