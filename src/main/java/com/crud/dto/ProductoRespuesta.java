package com.crud.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representación de un producto devuelta por la API REST.
 *
 * <p>Se utiliza en las respuestas del endpoint {@code GET /api/productos} para
 * exponer los datos de la entidad {@code ProductoRegistro} sin acoplar el
 * cliente a la capa de persistencia.</p>
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoRespuesta {
    /** Identificador único del producto. */
    private Long id;
    /** Nombre del producto. */
    private String nombre;
    /** Precio unitario del producto. */
    private Double precio;
    /** Talla del producto. */
    private int talla;
    /** Cantidad de unidades disponibles en stock. */
    private int stock;
}
