package com.isaque.gestao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.isaque.gestao.models.Venda;

public interface VendaRepository extends JpaRepository<Venda, Long> {
}