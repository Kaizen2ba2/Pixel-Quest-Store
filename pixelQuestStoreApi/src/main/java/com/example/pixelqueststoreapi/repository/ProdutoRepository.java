package com.example.pixelqueststoreapi.repository;

import com.example.pixelqueststoreapi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}