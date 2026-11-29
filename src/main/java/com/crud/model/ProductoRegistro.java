package com.crud.model;

import com.crud.dto.SolicitudActualizarProducto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA que representa una prenda en el inventario.
 *
 * <p>Se mapea a la tabla {@code registro_de_prendas} de la base de datos. Los
 * getters, setters y constructores se generan con Lombok mediante
 * {@link Data}, {@link NoArgsConstructor} y {@link AllArgsConstructor}.</p>
 */
@Entity
@Table(name = "registro_de_prendas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoRegistro {

    /** Identificador único del producto, generado automáticamente por la base de datos. */
    @Id // Se designa la clave primaria a "id"
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Se indica que el valor del ID se genera automáticamente por
                                                        // la base de datos
    private Long id; // int8 en DB

    /** Nombre de la prenda; no puede repetirse en el inventario. */
    @Column(name = "nombre", nullable = false, unique = true) // Se indica la columna de la tabla que mapea este
                                                              // atributo
    private String nombre; // varchar en DB

    /** Talla de la prenda. */
    @Column(name = "talla", nullable = false, unique = false)
    private Integer talla; // int2 en DB

    /** Precio unitario de la prenda. */
    @Column(name = "precio", nullable = false, unique = false)
    private Double precio; // float8 en DB

    /** Unidades disponibles de la prenda. */
    @Column(name = "stock", nullable = false, unique = false)
    private int stock;

    /**
     * Copia los datos de una solicitud de actualización en esta entidad.
     *
     * @param solicitud objeto con los nuevos valores de nombre, precio, talla y
     *                  stock
     */
    public void actualizar(SolicitudActualizarProducto solicitud) {
        this.nombre = solicitud.getNombre();
        this.precio = solicitud.getPrecio();
        this.talla = solicitud.getTalla();
        this.stock = solicitud.getStock();
    }

    /**
     * Ajusta el stock de la prenda sumando (o restando) una cantidad.
     *
     * @param cantidad número de unidades a añadir; un valor negativo descuenta
     *                 unidades del stock
     */
    public void modificarStock(int cantidad) {
        int nuevoStock = this.stock + cantidad;

        this.stock = nuevoStock;
    }
}
