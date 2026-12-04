package com.bootcamp.productos.model;

public class Producto {

    private Long id;
    private String estado;

    public Producto(Long id, String estado) {
        this.id = id;
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public void activar() {
        this.estado = "ACTIVO";
    }
}