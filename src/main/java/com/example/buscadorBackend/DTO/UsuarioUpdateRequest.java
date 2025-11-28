package com.example.buscadorBackend.DTO;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

    public class UsuarioUpdateRequest {

        @NotBlank
        private String nombreCompleto;

        @NotBlank
        @Email
        private String correo;

        // Opcional: si viene, se cambia; si no, se deja igual
        private String nuevaContrasena;

        private Boolean activo;

        private List<Long> rolesIds;

        public String getNombreCompleto() {
            return nombreCompleto;
        }

        public void setNombreCompleto(String nombreCompleto) {
            this.nombreCompleto = nombreCompleto;
        }

        public String getCorreo() {
            return correo;
        }

        public void setCorreo(String correo) {
            this.correo = correo;
        }

        public String getNuevaContrasena() {
            return nuevaContrasena;
        }

        public void setNuevaContrasena(String nuevaContrasena) {
            this.nuevaContrasena = nuevaContrasena;
        }

        public Boolean getActivo() {
            return activo;
        }

        public void setActivo(Boolean activo) {
            this.activo = activo;
        }

        public List<Long> getRolesIds() {
            return rolesIds;
        }

        public void setRolesIds(List<Long> rolesIds) {
            this.rolesIds = rolesIds;
        }
    }


