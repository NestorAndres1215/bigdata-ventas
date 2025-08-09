package com.example.procesador_ventas.service;

import com.example.procesador_ventas.model.Venta;
import com.example.procesador_ventas.repository.VentaRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class VentaConsumerService {

    private final VentaRepository ventaRepository;
    private final ObjectMapper objectMapper;

    public VentaConsumerService(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
        this.objectMapper = new ObjectMapper();
        System.out.println("✅ VentaConsumerService inicializado");
    }

    @KafkaListener(topics = "ventas", groupId = "procesador-group")
    public void consumirVenta(String mensaje) {
        System.out.println("Mensaje recibido RAW: " + mensaje); // <--- Esto para ver si llega algo
        try {
            Venta venta = objectMapper.readValue(mensaje, Venta.class);
            if (venta.getFecha() == null) {
                venta.setFecha(LocalDateTime.now());
            }
            ventaRepository.save(venta);
            System.out.println("✅ Venta guardada: " + venta.getProducto());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}