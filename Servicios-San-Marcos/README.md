# Microservicio servicios

Aplicación Spring Boot independiente para Veterinaria San Marcos. Escucha en el puerto $port y utiliza exclusivamente su propia base MySQL $dbName (puerto local $dbPort). No comparte tablas con Auth, Citas ni otros servicios.

## Inicio con Docker

1. Copia .env.example a .env.
2. Configura una clave JWT Base64 igual a la usada por Auth y los demás servicios, y credenciales propias para esta base.
3. Ejecuta docker compose up --build -d.
4. Servicios: http://localhost:8083/api/v1/servicios; Swagger: http://localhost:8083/swagger-ui/index.html.

El volumen $svc-mysql-data conserva los datos de esta base sin compartirlos con otras aplicaciones.
