package com.example.productor_ventas.model;


public class Venta {
    private String producto;
    private double precio;
    private String cliente;

    public Venta() {}
    public Venta(String producto, double precio, String cliente) {
        this.producto = producto;
        this.precio = precio;
        this.cliente = cliente;
    }

    public String getProducto() { return producto; }
    public void setProducto(String producto) { this.producto = producto; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
}