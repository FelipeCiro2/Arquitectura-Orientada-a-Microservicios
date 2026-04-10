package com.microservicios.inventario.controller;

import com.microservicios.inventario.model.StockResponse;
import com.microservicios.inventario.service.InventarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    private final InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @GetMapping
    public List<StockResponse> listarTodoElStock() {
        return inventarioService.consultarTodoElStock();
    }

    @GetMapping("/{productoId}")
    public ResponseEntity<StockResponse> consultarStock(@PathVariable Long productoId) {
        StockResponse stock = inventarioService.consultarStock(productoId);
        if (stock == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(stock);
    }

    @GetMapping("/{productoId}/disponibilidad")
    public ResponseEntity<Map<String, Object>> verificarDisponibilidad(
            @PathVariable Long productoId,
            @RequestParam(defaultValue = "1") int cantidad) {

        Map<String, Object> resultado =
                inventarioService.verificarDisponibilidad(productoId, cantidad);
        return ResponseEntity.ok(resultado);
    }
}
