package com.example.pixelqueststoreapi.repository;

import com.example.pixelqueststoreapi.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}