package com.crud.service;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.crud.dto.ProductoRespuesta;
import com.crud.dto.SolicitudActualizarProducto;
import com.crud.dto.SolicitudCreacionProducto;
import com.crud.model.ProductoRegistro;
import com.crud.repository.RepositorioDeProductos;
import jakarta.transaction.Transactional;

/**
 * Servicio que concentra la lógica de negocio del inventario de prendas.
 *
 * <p>Convierte los DTOs recibidos por el controlador en entidades, interactúa
 * con {@link RepositorioDeProductos} y devuelve DTOs de respuesta. Todas sus
 * operaciones se ejecutan dentro de una transacción.</p>
 */
@Service
@Transactional
public class RegistradorDeProductos {
    private final RepositorioDeProductos repositorioDeProductos;

    /**
     * Devuelve el inventario completo convertido a DTOs de respuesta.
     *
     * @return lista con todos los productos almacenados
     */
    public List<ProductoRespuesta> listarTodoElInventario() {

        List<ProductoRegistro> entidades = repositorioDeProductos.findAll();

        return entidades.stream()
                .map(entidad -> new ProductoRespuesta(
                        entidad.getId(),
                        entidad.getNombre(),
                        entidad.getPrecio(),
                        entidad.getTalla(),
                        entidad.getStock()))
                .collect(Collectors.toList());
    }

    /**
     * Crea el servicio con el repositorio que gestiona la persistencia.
     *
     * @param repositorioDeProductos repositorio JPA de productos
     */
    public RegistradorDeProductos(RepositorioDeProductos repositorioDeProductos) {
        this.repositorioDeProductos = repositorioDeProductos;
    }

    /**
     * Registra un producto nuevo en la base de datos.
     *
     * @param solicitud datos del producto a crear
     */
    public void crearProducto(SolicitudCreacionProducto solicitud) {

        ProductoRegistro producto = new ProductoRegistro();
        producto.setNombre(solicitud.getNombre());
        producto.setTalla(solicitud.getTalla());
        producto.setPrecio(solicitud.getPrecio());
        producto.setStock(solicitud.getStock());

        repositorioDeProductos.save(producto);
    }

    /**
     * Actualiza los datos de un producto ya existente.
     *
     * @param id         identificador del producto a actualizar
     * @param solicitud nuevos datos del producto
     * @throws IllegalArgumentException si no existe un producto con ese identificador
     */
    public void actualizarProducto(Long id, SolicitudActualizarProducto solicitud) {

        ProductoRegistro producto = obtenerProductoExistentePorId(id);
        producto.actualizar(solicitud);

        repositorioDeProductos.save(producto);
    }

    /**
     * Elimina un producto del inventario.
     *
     * @param id identificador del producto a eliminar
     * @throws IllegalArgumentException si no existe un producto con ese identificador
     */
    public void eliminarProducto(Long id) {
        obtenerProductoExistentePorId(id);
        repositorioDeProductos.deleteById(id);
    }

    /**
     * Modifica el stock de un producto sumando una cantidad.
     *
     * @param id       identificador del producto
     * @param cantidad unidades a añadir; si es negativo, se descuentan
     * @throws IllegalArgumentException si no existe un producto con ese identificador
     */
    public void modificarStock(Long id, int cantidad) {
        ProductoRegistro producto = obtenerProductoExistentePorId(id);

        producto.modificarStock(cantidad);
        repositorioDeProductos.save(producto);
    }

    /**
     * Busca un producto por su identificador.
     *
     * @param id identificador del producto buscado
     * @return la entidad encontrada
     * @throws IllegalArgumentException si no existe un producto con ese identificador
     */
    private ProductoRegistro obtenerProductoExistentePorId(Long id) {
        ProductoRegistro productoBuscado = repositorioDeProductos.findById(id).orElse(null);
        if (productoBuscado == null) {
            throw new IllegalArgumentException("El producto con ID " + id + " no existe.");
        }

        return productoBuscado;
    }
}


