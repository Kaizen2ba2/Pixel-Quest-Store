package com.example.pixelqueststoreapi.repository;

import com.example.pixelqueststoreapi.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}