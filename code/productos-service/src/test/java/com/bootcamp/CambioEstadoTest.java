package com.bootcamp.productos.service;

import com.bootcamp.productos.model.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CambioEstadoTest {

    @Test
    void shouldChangeProductStatusAfterActivation() {

        // Given
        Producto producto = new Producto(1L, "INACTIVO");
        ProductoService service = new ProductoService();

        // When
        service.activarProducto(producto);

        // Then
        assertEquals("ACTIVO", producto.getEstado());
    }
}