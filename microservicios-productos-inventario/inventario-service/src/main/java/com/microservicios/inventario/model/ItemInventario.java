package com.microservicios.inventario.model;

public class ItemInventario {

    private Long productoId;
    private int cantidadDisponible;
    private int cantidadReservada;
    private String ubicacionAlmacen;

    public ItemInventario() {}

    public ItemInventario(Long productoId, int cantidadDisponible,
                          int cantidadReservada, String ubicacionAlmacen) {
        this.productoId        = productoId;
        this.cantidadDisponible = cantidadDisponible;
        this.cantidadReservada  = cantidadReservada;
        this.ubicacionAlmacen   = ubicacionAlmacen;
    }

    public int getCantidadTotal() {
        return cantidadDisponible + cantidadReservada;
    }

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }

    public int getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(int cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    public int getCantidadReservada() { return cantidadReservada; }
    public void setCantidadReservada(int cantidadReservada) { this.cantidadReservada = cantidadReservada; }

    public String getUbicacionAlmacen() { return ubicacionAlmacen; }
    public void setUbicacionAlmacen(String ubicacionAlmacen) { this.ubicacionAlmacen = ubicacionAlmacen; }
}
