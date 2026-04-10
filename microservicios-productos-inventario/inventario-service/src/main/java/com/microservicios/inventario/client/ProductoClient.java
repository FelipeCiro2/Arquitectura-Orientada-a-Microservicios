package com.microservicios.inventario.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class ProductoClient {

    private final RestTemplate restTemplate;
    private final String productosServiceUrl;

    public ProductoClient(RestTemplate restTemplate,
                          @Value("${productos.service.url}") String productosServiceUrl) {
        this.restTemplate       = restTemplate;
        this.productosServiceUrl = productosServiceUrl;
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> obtenerProducto(Long productoId) {
        String url = productosServiceUrl + "/api/productos/" + productoId;
        try {
            return restTemplate.getForObject(url, Map.class);
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    public boolean existeProducto(Long productoId) {
        String url = productosServiceUrl + "/api/productos/" + productoId + "/existe";
        try {
            Boolean resultado = restTemplate.getForObject(url, Boolean.class);
            return Boolean.TRUE.equals(resultado);
        } catch (Exception e) {
            return false;
        }
    }
}
