package com.example.reportes_ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.reportes_ventas.model.Venta;


import java.util.List;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    @Query("SELECT DATE(v.fecha), SUM(v.precio) FROM Venta v GROUP BY DATE(v.fecha)")
    List<Object[]> ventasDiarias();

    @Query("SELECT v.producto, COUNT(v) FROM Venta v GROUP BY v.producto ORDER BY COUNT(v) DESC")
    List<Object[]> productosMasVendidos();
}
