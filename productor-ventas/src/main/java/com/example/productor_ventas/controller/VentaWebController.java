package com.example.productor_ventas.controller;

import com.example.productor_ventas.model.Venta;
import com.example.productor_ventas.service.VentaProducerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class VentaWebController {
    private final VentaProducerService ventaProducerService;

    public VentaWebController(VentaProducerService ventaProducerService) {
        this.ventaProducerService = ventaProducerService;
    }

    @GetMapping("/")
    public String mostrarFormulario(Model model) {
        model.addAttribute("venta", new Venta());
        return "formulario";
    }

    @PostMapping("/enviar")
    public String enviarVenta(@ModelAttribute Venta venta, Model model) {
        ventaProducerService.enviarVenta(venta);
        model.addAttribute("mensaje", "Venta enviada a Kafka con éxito ✅");
        model.addAttribute("venta", new Venta()); // limpiar formulario
        return "formulario";
    }
}