package com.isaque.gestao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.isaque.gestao.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
