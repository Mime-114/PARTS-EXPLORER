package com.example.buscadorBackend.repository;


import com.example.buscadorBackend.model.UsuarioJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<UsuarioJpaEntity, Long> {

    Optional<UsuarioJpaEntity> findByCorreoIgnoreCase(String correo);

}

