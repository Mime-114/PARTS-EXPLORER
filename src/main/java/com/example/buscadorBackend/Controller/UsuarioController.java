package com.example.buscadorBackend.Controller;

import com.example.buscadorBackend.DTO.*;
import com.example.buscadorBackend.model.RolJpaEntity;
import com.example.buscadorBackend.model.UsuarioJpaEntity;
import com.example.buscadorBackend.Services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;

    @CrossOrigin(origins = "http://localhost:4200/")
    @RestController
    @RequestMapping("/api/usuarios")
    public class UsuarioController {

        private final UsuarioService usuarioService;
        // Aquí más adelante podrías inyectar PasswordEncoder

        public UsuarioController(UsuarioService usuarioService) {
            this.usuarioService = usuarioService;
        }

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public UsuarioResponse crear(@Valid @RequestBody UsuarioRequest request) {
            UsuarioJpaEntity usuario = new UsuarioJpaEntity();
            usuario.setNombreCompleto(request.getNombreCompleto());
            usuario.setCorreo(request.getCorreo());

            // TODO: aplicar hash a la contraseña (por ahora directo)
            usuario.setContrasenaHash(request.getContrasena());

            UsuarioJpaEntity creado = usuarioService.crearUsuario(usuario, request.getRolesIds());
            return mapToResponse(creado);
        }

        @PutMapping("/{id}")
        public UsuarioResponse actualizar(@PathVariable Long id,
                                          @Valid @RequestBody UsuarioUpdateRequest request) {
            UsuarioJpaEntity datos = new UsuarioJpaEntity();
            datos.setNombreCompleto(request.getNombreCompleto());
            datos.setCorreo(request.getCorreo());

            if (request.getActivo() != null) {
                datos.setActivo(request.getActivo());
            } else {
                datos.setActivo(true);
            }

            if (request.getNuevaContrasena() != null && !request.getNuevaContrasena().isBlank()) {
                // TODO: aplicar hash a la contraseña
                datos.setContrasenaHash(request.getNuevaContrasena());
            }

            UsuarioJpaEntity actualizado = usuarioService.actualizarUsuario(
                    id,
                    datos,
                    request.getRolesIds()
            );

            return mapToResponse(actualizado);
        }

        @GetMapping("/{id}")
        public UsuarioResponse obtener(@PathVariable Long id) {
            UsuarioJpaEntity usuario = usuarioService.obtenerPorId(id);
            return mapToResponse(usuario);
        }

        @GetMapping
        public List<UsuarioResponse> listar() {
            return usuarioService.listarTodos().stream()
                    .map(this::mapToResponse)
                    .toList();
        }

        @DeleteMapping("/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void desactivar(@PathVariable Long id) {
            usuarioService.desactivarUsuario(id);
        }

        // =======================
        // MAPPER PRIVADO
        // =======================

        private UsuarioResponse mapToResponse(UsuarioJpaEntity u) {
            UsuarioResponse dto = new UsuarioResponse();
            dto.setId(u.getId());
            dto.setNombreCompleto(u.getNombreCompleto());
            dto.setCorreo(u.getCorreo());
            dto.setActivo(u.isActivo());

            List<String> nombresRoles = u.getRoles().stream()
                    .map(RolJpaEntity::getNombre)
                    .toList();
            dto.setRoles(nombresRoles);

            return dto;
        }
        @PostMapping("/login")
        public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
            LoginResponse response = usuarioService.login(request);
            return ResponseEntity.ok(response);
        }

    }

