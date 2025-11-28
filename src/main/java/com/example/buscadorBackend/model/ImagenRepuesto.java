package com.example.buscadorBackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "imagenes_repuesto")
public class ImagenRepuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_archivo", nullable = false)
    private String nombreArchivo;

    @Column(name = "tipo_contenido", nullable = false, length = 100)
    private String tipoContenido;

    @Column(name = "contenido_base64", nullable = false, columnDefinition = "TEXT")
    private String contenidoBase64;

    @ManyToOne(optional = false)
    @JoinColumn(name = "repuesto_id", nullable = false)
    private Repuesto repuesto;

        public ImagenRepuesto() {
        }

        public ImagenRepuesto(Long id, String nombreArchivo, String tipoContenido,
                              String contenidoBase64, Repuesto repuesto) {
            this.id = id;
            this.nombreArchivo = nombreArchivo;
            this.tipoContenido = tipoContenido;
            this.contenidoBase64 = contenidoBase64;
            this.repuesto = repuesto;
        }

        // Getters y setters

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getNombreArchivo() {
            return nombreArchivo;
        }

        public void setNombreArchivo(String nombreArchivo) {
            this.nombreArchivo = nombreArchivo;
        }

        public String getTipoContenido() {
            return tipoContenido;
        }

        public void setTipoContenido(String tipoContenido) {
            this.tipoContenido = tipoContenido;
        }

        public String getContenidoBase64() {
            return contenidoBase64;
        }

        public void setContenidoBase64(String contenidoBase64) {
            this.contenidoBase64 = contenidoBase64;
        }

        public Repuesto getRepuesto() {
            return repuesto;
        }

        public void setRepuesto(Repuesto repuesto) {
            this.repuesto = repuesto;
        }
    }
