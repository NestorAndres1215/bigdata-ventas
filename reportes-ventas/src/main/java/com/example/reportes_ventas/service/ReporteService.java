package com.example.reportes_ventas.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.reportes_ventas.repository.VentaRepository;

@Service
public class ReporteService {

    private final VentaRepository ventaRepository;

    public ReporteService(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    public List<Map<String, Object>> obtenerVentasDiarias() {
        return ventaRepository.ventasDiarias().stream()
                .map(arr -> Map.of(
                        "fecha", arr[0],
                        "total", arr[1]
                ))
                .collect(Collectors.toList());
    }

    public List<Map<String, Object>> obtenerProductosMasVendidos() {
        return ventaRepository.productosMasVendidos().stream()
                .map(arr -> Map.of(
                        "producto", arr[0],
                        "cantidad", arr[1]
                ))
                .collect(Collectors.toList());
    }
}
