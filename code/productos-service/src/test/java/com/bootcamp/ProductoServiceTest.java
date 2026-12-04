package com.bootcamp.productos.service;

import com.bootcamp.productos.model.Producto;
import com.bootcamp.productos.repository.ProductoRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository repository;

    @InjectMocks
    private ProductoService service;

    @Test
    void shouldValidateInteractionBetweenServiceAndRepository() {

        Long productoId = 1L;
        Producto producto = new Producto(productoId, "INACTIVO");

        when(repository.findById(productoId))
                .thenReturn(Optional.of(producto));

        when(repository.save(any(Producto.class)))
                .thenReturn(producto);


        Producto resultado = service.activarProducto(productoId);

   
        assertEquals("ACTIVO", resultado.getEstado());

        verify(repository, times(1)).findById(productoId);

        verify(repository, times(1)).save(producto);

        verifyNoMoreInteractions(repository);
    }
}