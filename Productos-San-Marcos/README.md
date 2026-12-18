# Microservicio Productos

API Spring Boot independiente para el inventario de Veterinaria San Marcos. Usa el puerto HTTP `8085` y únicamente su base MySQL `conecta_productos` (puerto local `3311`).

## Inicio con Docker

1. Copia `.env.example` a `.env`.
2. Configura credenciales propias y el mismo `JWT_SECRET` Base64 que Auth y los otros servicios.
3. Ejecuta `docker compose up --build -d`.
4. Catálogo: `http://localhost:8085/api/v1/productos`; Swagger: `http://localhost:8085/swagger-ui/index.html`.

El catálogo inicial contiene los 22 productos del catálogo anterior del proyecto. La aplicación crea sus tablas en esta base y mantiene el inventario separado de citas, servicios, carrito y autenticación.
