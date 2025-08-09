package com.example.reportes_ventas.controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.reportes_ventas.service.ReporteService;

import java.util.List;
import java.util.Map;

@RestController
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/reportes/ventas-diarias")
    public List<Map<String, Object>> ventasDiarias() {
        return reporteService.obtenerVentasDiarias();
    }

    @GetMapping("/reportes/productos-mas-vendidos")
    public List<Map<String, Object>> productosMasVendidos() {
        return reporteService.obtenerProductosMasVendidos();
    }
}