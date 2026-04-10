package com.microservicios.productos.service;

import com.microservicios.productos.model.Producto;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final List<Producto> productos = Arrays.asList(
        new Producto(1L, "Laptop Pro 15",   "Laptop de alto rendimiento", 2499.99, "Electrónica"),
        new Producto(2L, "Mouse Inalámbrico","Mouse ergonómico",            49.99,  "Periféricos"),
        new Producto(3L, "Teclado Mecánico", "Teclado con switches Cherry", 129.99, "Periféricos"),
        new Producto(4L, "Monitor 27",     "Monitor 4K IPS",              599.99, "Electrónica"),
        new Producto(5L, "Webcam HD",        "Cámara 1080p con micrófono",   89.99, "Periféricos")
    );

    public List<Producto> obtenerTodos() {
        return productos;
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return productos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public List<Producto> obtenerPorCategoria(String categoria) {
        return productos.stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase(categoria))
                .toList();
    }
}
