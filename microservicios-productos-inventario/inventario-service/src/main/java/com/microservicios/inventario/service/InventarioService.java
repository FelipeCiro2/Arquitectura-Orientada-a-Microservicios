package com.microservicios.inventario.service;

import com.microservicios.inventario.client.ProductoClient;
import com.microservicios.inventario.model.ItemInventario;
import com.microservicios.inventario.model.StockResponse;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class InventarioService {

    private final ProductoClient productoClient;

    private final List<ItemInventario> inventario = Arrays.asList(
        new ItemInventario(1L, 15,  3, "Almacén A - Estante 1"),
        new ItemInventario(2L, 80,  5, "Almacén A - Estante 2"),
        new ItemInventario(3L, 30, 10, "Almacén B - Estante 1"),
        new ItemInventario(4L,  4,  1, "Almacén B - Estante 3"),
        new ItemInventario(5L, 25,  0, "Almacén A - Estante 4")
    );

    public InventarioService(ProductoClient productoClient) {
        this.productoClient = productoClient;
    }

    public StockResponse consultarStock(Long productoId) {
        Optional<ItemInventario> itemOpt = inventario.stream()
                .filter(i -> i.getProductoId().equals(productoId))
                .findFirst();

        if (itemOpt.isEmpty()) {
            return null;
        }

        ItemInventario item = itemOpt.get();

        Map<String, Object> productoData = productoClient.obtenerProducto(productoId);

        StockResponse response = new StockResponse();
        response.setProductoId(productoId);
        response.setCantidadDisponible(item.getCantidadDisponible());
        response.setCantidadReservada(item.getCantidadReservada());
        response.setCantidadTotal(item.getCantidadTotal());
        response.setUbicacionAlmacen(item.getUbicacionAlmacen());
        response.setEnStock(item.getCantidadDisponible() > 0);

        if (productoData != null) {
            response.setNombreProducto((String)  productoData.get("nombre"));
            response.setCategoriaProducto((String) productoData.get("categoria"));
            response.setPrecioProducto(((Number)  productoData.get("precio")).doubleValue());
        } else {
            response.setNombreProducto("Producto no disponible en catálogo");
        }

        return response;
    }

    public List<StockResponse> consultarTodoElStock() {
        return inventario.stream()
                .map(item -> consultarStock(item.getProductoId()))
                .toList();
    }

    public Map<String, Object> verificarDisponibilidad(Long productoId, int cantidadSolicitada) {
        boolean productoExiste = productoClient.existeProducto(productoId);

        if (!productoExiste) {
            return Map.of(
                "productoId", productoId,
                "disponible", false,
                "mensaje", "El producto no existe en el catálogo"
            );
        }

        Optional<ItemInventario> itemOpt = inventario.stream()
                .filter(i -> i.getProductoId().equals(productoId))
                .findFirst();

        if (itemOpt.isEmpty()) {
            return Map.of(
                "productoId", productoId,
                "disponible", false,
                "mensaje", "Producto sin registro en inventario"
            );
        }

        int disponible = itemOpt.get().getCantidadDisponible();
        boolean hayStock = disponible >= cantidadSolicitada;

        return Map.of(
            "productoId",        productoId,
            "cantidadSolicitada", cantidadSolicitada,
            "cantidadDisponible", disponible,
            "disponible",        hayStock,
            "mensaje", hayStock
                ? "Stock suficiente"
                : "Stock insuficiente. Disponible: " + disponible
        );
    }
}
