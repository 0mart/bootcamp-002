
package com.bootcamp.productos.helper;

public class IvaHelper {

    private final double porcentajeIva;

    public IvaHelper(double porcentajeIva) {
        if (porcentajeIva < 0) {
            throw new IllegalArgumentException(
                "El porcentaje de IVA no puede ser negativo"
            );
        }

        this.porcentajeIva = porcentajeIva / 100.0;
    }

    public double calculateIva(double valorProducto) {

        if (valorProducto <= 0) {
            throw new IllegalArgumentException(
                "El valor del producto debe ser mayor que cero"
            );
        }

        return valorProducto * porcentajeIva;
    }
}
