package com.example.buscadorBackend.Services;

// UsuarioService.java
import com.example.buscadorBackend.DTO.LoginRequest;
import com.example.buscadorBackend.DTO.LoginResponse;
import com.example.buscadorBackend.model.UsuarioJpaEntity;

import java.util.List;

public interface UsuarioService {

    UsuarioJpaEntity crearUsuario(UsuarioJpaEntity usuario, List<Long> rolesIds);

    UsuarioJpaEntity actualizarUsuario(Long usuarioId, UsuarioJpaEntity datos, List<Long> rolesIds);

    UsuarioJpaEntity obtenerPorId(Long id);

    UsuarioJpaEntity obtenerPorCorreo(String correo);

    List<UsuarioJpaEntity> listarTodos();

    LoginResponse login(LoginRequest request);

    void desactivarUsuario(Long id);
}
