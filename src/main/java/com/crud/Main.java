 package com.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación web de gestión de inventario de prendas.
 *
 * <p>Esta clase arranca el contexto de Spring Boot, el servidor web embebido y
 * la conexión con la base de datos configurada en {@code application.properties}.</p>
 *
 * @see CargaDatosIniciales
 */
@SpringBootApplication
public class Main {

    /**
     * Inicia la aplicación Spring Boot.
     *
     * @param args argumentos de línea de comandos que Spring Boot procesa, por
     *             ejemplo {@code --server.port=8081} o los que indican la URL
     *             de la base de datos.
     */
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
    
}