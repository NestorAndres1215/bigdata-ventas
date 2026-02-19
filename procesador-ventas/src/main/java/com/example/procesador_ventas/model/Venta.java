package com.example.procesador_ventas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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

    @NotBlank(message = "El producto es obligatorio")
    @Size(max = 100, message = "El producto no puede exceder 100 caracteres")
    private String producto;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a 0")
    private Double precio;

    @NotBlank(message = "El cliente es obligatorio")
    @Size(max = 100, message = "El cliente no puede exceder 100 caracteres")
    private String cliente;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDateTime fecha;
}
