package com.crud.dto;

import lombok.Data;

/**
 * Datos recibidos en el cuerpo de una petición {@code POST /api/productos}
 * para registrar un producto nuevo.
 *
 * <p>Los getters, setters, {@code equals}, {@code hashCode} y {@code toString}
 * se generan automáticamente con Lombok mediante {@link Data}.</p>
 */
@Data
public class SolicitudCreacionProducto {

    /** Nombre del producto; debe ser único en el inventario. */
    private String nombre;

    /** Precio unitario del producto. */
    private Double precio;

    /** Talla del producto. */
    private int talla;

    /** Cantidad de unidades disponibles en stock. */
    private int stock;
}
