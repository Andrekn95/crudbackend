# Factura (Backend)

Pequeñas instrucciones para ejecutar el proyecto localmente (para el profesor o cualquier revisor).

Requisitos
- Java 17
- PostgreSQL (puede ser local o remoto)
- (Opcional) Maven instalado. No es necesario si se usa el wrapper `mvnw` incluido.

1) Preparar base de datos
- Crear la base de datos (ejemplo con `psql` o pgAdmin):

```sql
CREATE DATABASE "Factura";
-- (opcional) crear usuario y asignar permisos
-- CREATE USER mi_usuario WITH ENCRYPTED PASSWORD 'mi_password';
-- GRANT ALL PRIVILEGES ON DATABASE "Factura" TO mi_usuario;
```

2) Configurar credenciales
- No incluyas contraseñas en el repo. Hay dos opciones para proveer credenciales al ejecutar la aplicación:

A) Editar `src/main/resources/application.properties` (no recomendado para entrega pública):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/Factura
spring.datasource.username=postgres
spring.datasource.password=tu_password
```

B) Usar el archivo de ejemplo `application.properties.example` (recomendado):
- Copiar `src/main/resources/application.properties.example` a `src/main/resources/application.properties` y rellenar valores.

C) Usar variables de entorno (recomendado para pruebas/entrega):
- En PowerShell (temporal para la sesión):

```powershell
$env:SPRING_DATASOURCE_PASSWORD = 'tu_password'
$env:SPRING_DATASOURCE_USERNAME = 'postgres'
```

- O pasar propiedades JVM al ejecutar el JAR:

```powershell
java -Dspring.datasource.username=postgres -Dspring.datasource.password=tu_password -jar target\factura-0.0.1-SNAPSHOT.jar
```

3) Compilar y ejecutar
- Desde la carpeta `factura` (usa el *wrapper* incluido):

```powershell
Set-Location -Path 'C:\ruta\a\factura'
.\mvnw.cmd -DskipTests package
.\mvnw.cmd spring-boot:run
```

- O ejecutar el JAR generado:

```powershell
java -jar target\factura-0.0.1-SNAPSHOT.jar
```

4) Qué esperar
- La aplicación usa Hibernate JPA con `spring.jpa.hibernate.ddl-auto=update` (configurable). Al arrancar, Hibernate creará o actualizará las tablas en el schema `public` según las entidades.
- Revisa la consola para ver mensajes de conexión JDBC y sentencias DDL si `spring.jpa.show-sql=true`.

5) Recomendaciones
- Para producción, no uses `ddl-auto=update`: usa migraciones controladas con Flyway o Liquibase. Puedo añadir Flyway si lo deseas.
- No comites contraseñas en el repo; usa `application.properties.example` y variables de entorno.

Contacto
- Si hay problemas al arrancar, copia las últimas ~200 líneas de la consola y pégalas en el issue o mensaje para diagnóstico.

---
Archivo generado automáticamente por el asistente para facilitar la entrega.
