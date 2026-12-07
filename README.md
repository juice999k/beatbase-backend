# BeatBase API

Spring Boot 3.5.8, Java 21, MySQL 8.4. Desde esta carpeta: `./mvnw.cmd test` y `./mvnw.cmd spring-boot:run` en Windows. En Linux/macOS usar `sh mvnw test` y `sh mvnw spring-boot:run`.

MySQL debe ejecutarse según el compose.yaml de la entrega (localhost:3308, base beatbase). Variables y valores locales de demostración en src/main/resources/application.properties. Para otro entorno configurar DB_URL, DB_USER, DB_PASSWORD y JWT_SECRET según los nombres declarados en ese archivo.

Contrato: http://localhost:8080/v3/api-docs. Swagger: http://localhost:8080/swagger-ui.html. API: /api/v1. El esquema exportado se encuentra en schema-mysql.sql; la aplicación crea/actualiza el esquema mediante JPA y carga datos ficticios al iniciar.

## Ejecución independiente

Requisitos: JDK 21 y Docker Desktop con contenedores Linux. Desde la raíz de este repositorio:

```powershell
docker compose up -d
docker compose ps
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

Esperar a que MySQL figure como `healthy` antes de iniciar Spring Boot. El contenedor usa el puerto local 3308. Maven Wrapper descarga Maven y dependencias durante la primera ejecución.

Comprobar la API en http://localhost:8080/api/v1/health y Swagger en http://localhost:8080/swagger-ui.html.

Frontend React: https://github.com/juice999k/beatbase-web. En otra terminal, clonar ese repositorio y ejecutar `npm ci` y `npm run dev`.

Cuentas ficticias: `admin.beatbase@gmail.com / admin123`, `vendedor.beatbase@gmail.com / vendor123` y `cliente.beatbase@gmail.com / cliente123`. El pago y la credencial musical son simulados.

Las contraseñas del compose son valores locales de demostración. No usar estos valores en un servicio público. `JWT_SECRET` admite una clave propia; si no se configura, la aplicación genera una clave temporal por arranque. No publicar claves, tokens ni la configuración de un entorno real.

JUnit y MockMvc utilizan H2 aislado. Los reportes se generan en `target/site/jacoco/index.html` al ejecutar las pruebas; las evidencias e informes académicos se entregan por separado.

Para detener MySQL conservando sus datos: `docker compose stop`.
