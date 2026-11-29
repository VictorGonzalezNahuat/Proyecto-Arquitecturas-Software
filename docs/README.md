# Documentación del Proyecto

- **Documentación:** [`apidocs/index.html`](apidocs/index.html)

## Genrar la documentación

La generación depende de JDK 21 (Lombok no procesa anotaciones con el JDK 27
que trae Homebrew por defecto). Desde la raíz del proyecto:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
mvn clean compile javadoc:javadoc -DadditionalJOption=-Xdoclint:-missing
cp -R target/site/apidocs docs/apidocs
```

`target/site/apidocs` es la salida temporal de Maven; `docs/apidocs` es la copia
que se entrega y se versiona. No editar los archivos HTML a mano: cualquier
cambio debe hacerse en los comentarios Javadoc y luego regenerarse.
