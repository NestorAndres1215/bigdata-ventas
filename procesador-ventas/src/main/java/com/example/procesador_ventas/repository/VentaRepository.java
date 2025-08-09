package com.example.procesador_ventas.repository;

import com.example.procesador_ventas.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Long> {
}