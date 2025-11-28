package com.example.buscadorBackend.Services.impl;

import com.example.buscadorBackend.DTO.LoginRequest;
import com.example.buscadorBackend.DTO.LoginResponse;
import com.example.buscadorBackend.model.RolJpaEntity;
import com.example.buscadorBackend.model.UsuarioJpaEntity;
import com.example.buscadorBackend.repository.RolRepository;
import com.example.buscadorBackend.repository.UsuarioRepository;
import com.example.buscadorBackend.Services.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository,
                              RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
    }

    @Override
    @Transactional
    public UsuarioJpaEntity crearUsuario(UsuarioJpaEntity usuario, List<Long> rolesIds) {
        var roles = new HashSet<RolJpaEntity>();
        if (rolesIds != null) {
            for (Long rolId : rolesIds) {
                RolJpaEntity rol = rolRepository.findById(rolId)
                        .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado: " + rolId));
                roles.add(rol);
            }
        }
        usuario.setRoles(roles);
        return usuarioRepository.save(usuario);
    }

    @Override
    @Transactional
    public UsuarioJpaEntity actualizarUsuario(Long usuarioId, UsuarioJpaEntity datos, List<Long> rolesIds) {
        UsuarioJpaEntity existente = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        existente.setNombreCompleto(datos.getNombreCompleto());
        existente.setCorreo(datos.getCorreo());
        existente.setActivo(datos.isActivo());

        if (datos.getContrasenaHash() != null && !datos.getContrasenaHash().isBlank()) {
            existente.setContrasenaHash(datos.getContrasenaHash());
        }

        if (rolesIds != null) {
            var nuevosRoles = new HashSet<RolJpaEntity>();
            for (Long rolId : rolesIds) {
                RolJpaEntity rol = rolRepository.findById(rolId)
                        .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado: " + rolId));
                nuevosRoles.add(rol);
            }
            existente.setRoles(nuevosRoles);
        }

        return usuarioRepository.save(existente);
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioJpaEntity obtenerPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioJpaEntity obtenerPorCorreo(String correo) {
        return usuarioRepository.findByCorreoIgnoreCase(correo)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioJpaEntity> listarTodos() {
        return usuarioRepository.findAll();
    }

    @Override
    @Transactional
    public void desactivarUsuario(Long id) {
        UsuarioJpaEntity usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        usuario.setActivo(false);
        usuarioRepository.save(usuario);
    }

    // 🔐 LOGIN
    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {

        // 1. Buscar usuario por correo
        UsuarioJpaEntity usuario = usuarioRepository
                .findByCorreoIgnoreCase(request.getCorreo())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Credenciales incorrectas"
                ));

        // 2. Validar si está activo
        if (!usuario.isActivo()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Usuario desactivado"
            );
        }

        // 3. Validar contraseña
        // Ajusta el nombre del campo de LoginRequest según lo tengas (password / contrasena / etc.)
        if (!usuario.getContrasenaHash().equals(request.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Credenciales incorrectas"
            );
        }

        // 4. Respuesta
        return new LoginResponse(
                usuario.getId(),
                usuario.getNombreCompleto(),
                usuario.getCorreo(),
                "Ingreso exitoso"
        );
    }
}
