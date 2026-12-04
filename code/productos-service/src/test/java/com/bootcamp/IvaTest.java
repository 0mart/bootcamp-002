
package com.bootcamp.productos.helper;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IvaHelperTest {

    @Test
    void calcularIvaCorrectamente() {

        // Given
        double porcentajeIva = 16.0;
        double valorProducto = 100.0;

        IvaHelper helper = new IvaHelper(porcentajeIva);
        double ivaCalculado = helper.calculateIva(valorProducto);

        assertEquals(16.0, ivaCalculado, 0.001);
    }
}
