package com.example.productor_ventas.service;

import com.example.productor_ventas.model.Venta;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class VentaProducerService {

     private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public VentaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = new ObjectMapper();
    }

    public void enviarVenta(Venta venta) {
        try {
            String ventaJson = objectMapper.writeValueAsString(venta);
            kafkaTemplate.send("ventas", ventaJson);
            System.out.println("Venta enviada a Kafka: " + ventaJson);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializando venta", e);
        }
    }
}
