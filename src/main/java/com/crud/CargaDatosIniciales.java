package com.crud;

import java.io.InputStream;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import com.crud.model.ProductoRegistro;
import com.crud.repository.RepositorioDeProductos;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Carga el inventario inicial desde el archivo {@code productos.json} cuando
 * la base de datos está vacía.
 *
 * <p>Implementa {@link CommandLineRunner}, por lo que se ejecuta automáticamente
 * justo después de que Spring Boot haya inicializado el contexto de la aplicación.</p>
 */
@Component
public class CargaDatosIniciales implements CommandLineRunner {

    private final RepositorioDeProductos repositorio;
    private final ObjectMapper objectMapper;

    /**
     * Crea el componente encargado de la carga inicial.
     *
     * @param repositorio repositorio JPA de productos, usado para consultar y
     *                    guardar las entidades
     * @param objectMapper convertidor de JSON a objetos utilizado para leer
     *                     {@code productos.json}
     */
    public CargaDatosIniciales(RepositorioDeProductos repositorio, ObjectMapper objectMapper) {
        this.repositorio = repositorio;
        this.objectMapper = objectMapper;
    }

    /**
     * Lee el archivo {@code productos.json} y guarda los productos en la base de
     * datos únicamente si todavía no hay registros.
     *
     * @param args argumentos con los que se inició la aplicación; no se utilizan
     * @throws Exception si el archivo no se puede leer, el JSON no es válido o
     *                   ocurre un error al guardar en la base de datos
     */
    @Override
    public void run(String... args) throws Exception {
        if (repositorio.count() == 0) {
            InputStream inputStream = new ClassPathResource("productos.json").getInputStream();
            List<ProductoRegistro> productos = objectMapper.readValue(
                inputStream,
                new TypeReference<List<ProductoRegistro>>() {}
            );
            repositorio.saveAll(productos);
        }
    }
}