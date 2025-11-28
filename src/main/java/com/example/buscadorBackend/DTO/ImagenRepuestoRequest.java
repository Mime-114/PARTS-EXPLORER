package com.example.buscadorBackend.DTO;

import jakarta.validation.constraints.NotBlank;

    public class ImagenRepuestoRequest {

        @NotBlank
        private String nombreArchivo;

        @NotBlank
        private String tipoContenido; // "image/png", "image/jpeg"

        @NotBlank
        private String contenidoBase64;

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
    }


