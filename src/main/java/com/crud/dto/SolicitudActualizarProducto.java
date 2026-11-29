package com.crud.dto;

import lombok.Data;

/**
 * Datos recibidos en el cuerpo de una petición {@code PUT /api/productos/{id}}
 * para actualizar un producto existente.
 *
 * <p>Los getters, setters, {@code equals}, {@code hashCode} y {@code toString}
 * se generan automáticamente con Lombok mediante {@link Data}.</p>
 */
@Data
public class SolicitudActualizarProducto {
    /** Nombre nuevo del producto. */
    private String nombre;
    /** Precio unitario nuevo del producto. */
    private Double precio;
    /** Talla nueva del producto. */
    private int talla;
    /** Cantidad nueva de unidades disponibles en stock. */
    private int stock;
}
