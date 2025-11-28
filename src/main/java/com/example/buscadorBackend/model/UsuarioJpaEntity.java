package com.example.buscadorBackend.model;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(
        name = "usuarios",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_usuario_correo", columnNames = "correo")
        }
)
    public class UsuarioJpaEntity {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "nombre_completo", nullable = false, length = 150)
        private String nombreCompleto;

        @Column(nullable = false, length = 120)
        private String correo;

        // Siempre guardar HASH, nunca la contraseña en texto plano
        @Column(name = "contrasena_hash", nullable = false, length = 255)
        private String contrasenaHash;

        @Column(nullable = false)
        private boolean activo = true;

        @ManyToMany(fetch = FetchType.LAZY)
        @JoinTable(
                name = "usuarios_roles",
                joinColumns = @JoinColumn(name = "usuario_id"),
                inverseJoinColumns = @JoinColumn(name = "rol_id")
        )
        private Set<RolJpaEntity> roles = new HashSet<>();

        public UsuarioJpaEntity() {
        }

        public UsuarioJpaEntity(Long id, String nombreCompleto, String correo,
                                String contrasenaHash, boolean activo) {
            this.id = id;
            this.nombreCompleto = nombreCompleto;
            this.correo = correo;
            this.contrasenaHash = contrasenaHash;
            this.activo = activo;
        }

        // Getters y setters

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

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

        public String getContrasenaHash() {
            return contrasenaHash;
        }

        public void setContrasenaHash(String contrasenaHash) {
            this.contrasenaHash = contrasenaHash;
        }

        public boolean isActivo() {
            return activo;
        }

        public void setActivo(boolean activo) {
            this.activo = activo;
        }

        public Set<RolJpaEntity> getRoles() {
            return roles;
        }

        public void setRoles(Set<RolJpaEntity> roles) {
            this.roles = roles;
        }
    }


