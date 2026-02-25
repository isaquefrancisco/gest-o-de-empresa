package com.isaque.gestao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.isaque.gestao.models.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}