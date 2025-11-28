package com.example.buscadorBackend.DTO;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

    public class UsuarioRequest {

        @NotBlank
        private String nombreCompleto;

        @NotBlank
        @Email
        private String correo;

        @NotBlank
        private String contrasena; // en texto plano desde el front

        @NotEmpty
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

        public String getContrasena() {
            return contrasena;
        }

        public void setContrasena(String contrasena) {
            this.contrasena = contrasena;
        }

        public List<Long> getRolesIds() {
            return rolesIds;
        }

        public void setRolesIds(List<Long> rolesIds) {
            this.rolesIds = rolesIds;
        }
    }


