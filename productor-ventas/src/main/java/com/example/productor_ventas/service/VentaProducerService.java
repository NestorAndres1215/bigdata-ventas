package com.example.productor_ventas.service;

import com.example.productor_ventas.model.Venta;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VentaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void enviarVenta(Venta venta) throws JsonProcessingException {
        String ventaJson = objectMapper.writeValueAsString(venta);
        kafkaTemplate.send("ventas", ventaJson);
    }
}
