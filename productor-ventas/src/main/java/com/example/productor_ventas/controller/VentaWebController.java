package com.example.productor_ventas.controller;

import com.example.productor_ventas.model.Venta;
import com.example.productor_ventas.service.VentaProducerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class VentaWebController {
    private final VentaProducerService ventaProducerService;

    @GetMapping("/")
    public String mostrarFormulario(Model model) {
        model.addAttribute("venta", new Venta());
        return "formulario";
    }

    @PostMapping("/enviar")
    public String enviarVenta(@ModelAttribute Venta venta, Model model) throws JsonProcessingException {
        ventaProducerService.enviarVenta(venta);
        model.addAttribute("mensaje", "Venta enviada a Kafka con éxito ✅");
        model.addAttribute("venta", new Venta());
        return "formulario";
    }
}