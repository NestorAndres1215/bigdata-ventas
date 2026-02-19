package com.example.procesador_ventas.service;

import com.example.procesador_ventas.model.Venta;
import com.example.procesador_ventas.repository.VentaRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class VentaConsumerService {

    private final VentaRepository ventaRepository;
    private final ObjectMapper objectMapper;


    @KafkaListener(topics = "ventas", groupId = "procesador-group")
    public void consumirVenta(String mensaje) throws JsonProcessingException {

        Venta venta = objectMapper.readValue(mensaje, Venta.class);
        if (venta.getFecha() == null) {
            venta.setFecha(LocalDateTime.now());
        }
        ventaRepository.save(venta);

    }
}