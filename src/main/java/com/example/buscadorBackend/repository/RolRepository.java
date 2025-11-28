package com.example.buscadorBackend.repository;

// RolRepository.java
import com.example.buscadorBackend.model.RolJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository extends JpaRepository<RolJpaEntity, Long> {
}
