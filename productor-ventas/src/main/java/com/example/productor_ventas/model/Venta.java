package com.example.productor_ventas.model;


import lombok.*;

@Data               
@NoArgsConstructor 
@AllArgsConstructor   
@Builder 
public class Venta {
    private String producto;
    private double precio;
    private String cliente;
}
