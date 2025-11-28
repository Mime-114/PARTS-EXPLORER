package com.example.buscadorBackend.DTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

    public class RepuestoRequest {

        @NotBlank
        private String codigo;

        @NotBlank
        private String nombre;

        private String descripcionTecnica;
        private String dimensiones;
        private String materiales;
        private String compatibilidades;


        // @NotNull(message = "categoriaId no debe ser nulo")
        private Long categoriaId;

        // @NotNull(message = "marcaId no debe ser nulo")
        private Long marcaId;

        // Puede ser null si el repuesto no está ligado a un diagrama
        private Long diagramaId;

        // Imágenes en base64 (puede ser null o lista vacía)
        private List<ImagenRepuestoRequest> imagenes;

        private String categoriaNombre;
        private String marcaNombre;
        private String diagramaNombre;
        private String diagramaDescripcion;
        private String diagramaImagenBase64;
        // Getters y setters

        public String getDiagramaImagenBase64() {
            return diagramaImagenBase64;
        }

        public void setDiagramaImagenBase64(String diagramaImagenBase64) {
            this.diagramaImagenBase64 = diagramaImagenBase64;
        }
        public String getDiagramaDescripcion() {
            return diagramaDescripcion;
        }

        public void setDiagramaDescripcion(String diagramaDescripcion) {
            this.diagramaDescripcion = diagramaDescripcion;
        }

        public String getDiagramaNombre() {
            return diagramaNombre;
        }

        public void setDiagramaNombre(String diagramaNombre) {
            this.diagramaNombre = diagramaNombre;
        }

        public String getMarcaNombre() {
            return marcaNombre;
        }

        public void setMarcaNombre(String marcaNombre) {
            this.marcaNombre = marcaNombre;
        }

        public String getCategoriaNombre() {
            return categoriaNombre;
        }

        public void setCategoriaNombre(String categoriaNombre) {
            this.categoriaNombre = categoriaNombre;

        }
        public String getCodigo() {
            return codigo;
        }

        public void setCodigo(String codigo) {
            this.codigo = codigo;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getDescripcionTecnica() {
            return descripcionTecnica;
        }

        public void setDescripcionTecnica(String descripcionTecnica) {
            this.descripcionTecnica = descripcionTecnica;
        }

        public String getDimensiones() {
            return dimensiones;
        }

        public void setDimensiones(String dimensiones) {
            this.dimensiones = dimensiones;
        }

        public String getMateriales() {
            return materiales;
        }

        public void setMateriales(String materiales) {
            this.materiales = materiales;
        }

        public String getCompatibilidades() {
            return compatibilidades;
        }

        public void setCompatibilidades(String compatibilidades) {
            this.compatibilidades = compatibilidades;
        }

        public Long getCategoriaId() {
            return categoriaId;
        }

        public void setCategoriaId(Long categoriaId) {
            this.categoriaId = categoriaId;
        }

        public Long getMarcaId() {
            return marcaId;
        }

        public void setMarcaId(Long marcaId) {
            this.marcaId = marcaId;
        }

        public Long getDiagramaId() {
            return diagramaId;
        }

        public void setDiagramaId(Long diagramaId) {
            this.diagramaId = diagramaId;
        }

        public List<ImagenRepuestoRequest> getImagenes() {
            return imagenes;
        }

        public void setImagenes(List<ImagenRepuestoRequest> imagenes) {
            this.imagenes = imagenes;
        }
    }
