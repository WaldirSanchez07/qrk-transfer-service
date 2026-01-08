# qrk-transfer-service

Este proyecto utiliza Quarkus.</br>
[[Estructura del proyecto](structure%2Fstructure.md)]

## Ejecutar la aplicación en modo de desarrollo

Puede ejecutar su aplicación en modo de desarrollo que permite la codificación en vivo usando:

```shell script
mvn quarkus:dev -Dquarkus.profile=local
```

> **_NOTE:_**  Quarkus ahora se entrega con una interfaz de desarrollo, que está disponible solo en modo de desarrollo
> en: <http://localhost:8091/q/dev/>.

## Empaquetado y ejecución de la aplicación

La aplicación se puede empaquetar usando:

```shell script
mvn clean package
```

Genera el archivo `quarkus-run.jar` en el directorio `qrk-transfer-app/target/quarkus-app/`.
Tenga en cuenta que las dependencias se copian en el directorio `qrk-transfer-app/target/quarkus-app/lib/`.

La aplicación ahora se puede ejecutar con:

```shell script
java -jar -Dquarkus.profile=local qrk-transfer-app/target/quarkus-app/quarkus-run.jar
```

Ejecutar jar con el perfil uat usando config server:

```shell script
java -Dquarkus.profile=uat \
     -Dquarkus.http.port=8091 \
     -Dquarkus.spring-cloud-config.enabled=true \
     -Dquarkus.spring-cloud-config.url=http://localhost:8888 \
     -jar qrk-transfer-app/target/quarkus-app/quarkus-run.jar
```

Para los pasos siguientes debe tener docker instalado e iniciado.

## Creando imagen de JVM

Debió haber ejecutado `mvn package` como base para crear la imagen en docker:

```shell script
docker build -f docker/Dockerfile.jvm -t qrk/qrk-transfer-service:1.0.0 .
```

Ejecutar la imagen en docker

```shell script
docker run -i --rm -p 8091:8080 \
  -e QUARKUS_HTTP_PORT=8080 \
  -e QUARKUS_DATASOURCE_JDBC_URL=jdbc:postgresql://host.docker.internal:5432/nsqlquarkus \
  --name qrk-transfer-service \
  qrk/qrk-transfer-service:1.0.0
```

## Creando imagen nativa

No es necesario tener GraalVM instalado.</br>
Debe especificar el perfil para la creación de la imagen nativa.</br>
Puede ejecutar la compilación ejecutable nativa en un contenedor usando:

```shell script
mvn clean package -Dnative -Dquarkus.profile=uat -Dquarkus.native.container-build=true
```

Crear imagen nativa en docker usando:

```shell script
docker build -f docker/Dockerfile.native -t qrk/qrk-transfer-service:native .
```

Ejecutar la imagen en docker

```shell script
docker run -i --rm -p 8091:8080 \
  -e QUARKUS_HTTP_PORT=8080 \
  -e QUARKUS_PROFILE=uat \
  -e QUARKUS_DATASOURCE_JDBC_URL=jdbc:postgresql://host.docker.internal:5432/nsqlquarkus \
  --name qrk-transfer-service \
  qrk/qrk-transfer-service:native
```

## Dependencias

- JDBC Driver - H2 ([guide](https://quarkus.io/guides/datasource)): Conectarse a la base de datos H2 a través de JDBC
- REST Jackson ([guide](https://quarkus.io/guides/rest#json-serialisation)): Compatibilidad con la serialización de
  Jackson para Quarkus REST.
- YAML Configuration ([guide](https://quarkus.io/guides/config-yaml)): Utilice YAML para configurar su aplicación
  Quarkus
- Hibernate ORM with Panache ([guide](https://quarkus.io/guides/hibernate-orm-panache)): Simplifique su código de
  persistencia para Hibernate ORM a través del registro activo o el patrón de repositorio
- MapStruct ([guide](https://mapstruct.org/news/2019-12-06-mapstruct-and-quarkus)): Conversión de tipos mediante
  Mapstruct

## Configuraciones

### YAML Config

Por defecto debe existir el YML base: `qrk-transfer-app/src/main/resources/application.yml`.
