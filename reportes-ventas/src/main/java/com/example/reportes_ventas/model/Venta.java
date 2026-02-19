package com.example.reportes_ventas.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas")
@Data
@NoArgsConstructor    
@AllArgsConstructor   
@Builder             
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String producto;
    private double precio;
    private String cliente;
    private LocalDateTime fecha;
}
