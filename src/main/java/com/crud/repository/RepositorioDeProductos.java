package com.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.crud.model.ProductoRegistro;

/**
 * Repositorio JPA para acceder a los productos del inventario.
 *
 * <p>Extiende {@link JpaRepository}, por lo que hereda las operaciones CRUD
 * básicas ({@code save}, {@code findById}, {@code findAll}, {@code deleteById},
 * {@code count}, etc.) para la entidad {@link ProductoRegistro} cuyo
 * identificador es de tipo {@link Long}. Hibernate implementa esta interfaz
 * automáticamente en tiempo de ejecución.</p>
 */
public interface RepositorioDeProductos extends JpaRepository<ProductoRegistro, Long> {

}