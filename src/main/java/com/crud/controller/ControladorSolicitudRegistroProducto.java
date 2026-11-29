package com.crud.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crud.dto.ProductoRespuesta;
import com.crud.dto.SolicitudActualizarProducto;
import com.crud.dto.SolicitudCreacionProducto;
import com.crud.service.RegistradorDeProductos;

import jakarta.validation.Valid;

/**
 * Controlador REST que expone las operaciones de alta, consulta, modificación
 * y baja del inventario bajo la ruta base {@code /api/productos}.
 *
 * <p>Permite peticiones desde cualquier origen mediante {@link CrossOrigin} y
 * valida los cuerpos JSON recibidos antes de pasarlos a la capa de servicio.</p>
 */
@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ControladorSolicitudRegistroProducto {

    /** Mensaje devuelto cuando un producto se registra correctamente. */
    public static final String MENSAJE_CREACION_EXITOSA = "Se registró el producto exitosamente";
    /** Mensaje devuelto cuando un producto se actualiza correctamente. */
    public static final String MENSAJE_ACTUALIZACION_EXITOSA = "El producto se actualizó exitosamente";
    /** Mensaje devuelto cuando un producto se elimina correctamente. */
    public static final String MENSAJE_ELIMINACION_EXITOSA = "El producto se eliminó exitosamente";

    private final RegistradorDeProductos registroProductoServicio;

    /**
     * Crea el controlador con el servicio de productos que realizará las
     * operaciones de negocio.
     *
     * @param registroProductoServicio servicio encargado de gestionar el inventario
     */
    public ControladorSolicitudRegistroProducto(RegistradorDeProductos registroProductoServicio) {
        this.registroProductoServicio = registroProductoServicio;
    }

    /**
     * Devuelve todos los productos del inventario.
     *
     * @return respuesta HTTP 200 con la lista de {@link ProductoRespuesta}
     */
    @GetMapping
    public ResponseEntity<List<ProductoRespuesta>> obtenerInventarioCompleto() {

        List<ProductoRespuesta> listaProductos = registroProductoServicio.listarTodoElInventario();

        // Retorna 200 OK con la lista en formato JSON
        return ResponseEntity.ok(listaProductos);
    }

    /**
     * Registra un producto nuevo a partir de los datos recibidos en el cuerpo
     * de la petición.
     *
     * @param solicitud datos del producto a crear; se validan antes de usarlos
     * @return respuesta HTTP 201 con {@link #MENSAJE_CREACION_EXITOSA}
     */
    @PostMapping
    public ResponseEntity<String> registrarNuevoProducto(@Valid @RequestBody SolicitudCreacionProducto solicitud) {
        registroProductoServicio.crearProducto(solicitud);
        return ResponseEntity.status(HttpStatus.CREATED).body(MENSAJE_CREACION_EXITOSA);
    }

    /**
     * Actualiza los datos de un producto existente.
     *
     * @param id         identificador del producto a modificar
     * @param solicitud nuevos datos del producto; se validan antes de usarlos
     * @return respuesta HTTP 200 con {@link #MENSAJE_ACTUALIZACION_EXITOSA}
     */
    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarProducto(@PathVariable Long id,
            @Valid @RequestBody SolicitudActualizarProducto solicitud) {

        registroProductoServicio.actualizarProducto(id, solicitud);
        return ResponseEntity.ok(MENSAJE_ACTUALIZACION_EXITOSA);
    }

    /**
     * Elimina un producto por su identificador.
     *
     * @param id identificador del producto a eliminar
     * @return respuesta HTTP 200 con {@link #MENSAJE_ELIMINACION_EXITOSA}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarProducto(@PathVariable Long id) {

        registroProductoServicio.eliminarProducto(id);

        return ResponseEntity.ok(MENSAJE_ELIMINACION_EXITOSA);
    }
}
