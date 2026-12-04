## Reglas de negocio
Para esta POC consideraremos las siguientes reglas:
El precio del producto debe ser mayor que cero.
El porcentaje de descuento debe estar entre 0% y 100%.
El descuento se calcula sobre el precio original.
El precio final es el precio original menos el descuento.
Un descuento de 0% no modifica el precio.
Un descuento de 100% deja el precio final en cero.

Ejemplo:
Precio del producto: $1,000.00
Porcentaje de descuento: 20%
Descuento calculado: $200.00
Precio final: $800.00

Descripción de las pruebas correspondientes
Ejemplo: Calcular descuento del 20%
Dado: Un producto con precio de $1,000.00.
Y: Un porcentaje de descuento del 20%.
Cuando: Se invoca el método calculateDiscount().
Entonces: El descuento calculado debe ser $200.00.