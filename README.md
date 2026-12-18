# Backend San Marcos

Este repositorio agrupa cuatro microservicios independientes. Cada servicio tiene su propia aplicación Spring Boot, archivo Docker Compose y base de datos MySQL.

| Microservicio | Puerto API | Puerto MySQL local | Carpeta |
|---|---:|---:|---|
| Citas | 8082 | 3308 | [Citas-San-Marcos](Citas-San-Marcos/) |
| Servicios | 8083 | 3309 | [Servicios-San-Marcos](Servicios-San-Marcos/) |
| Carrito | 8084 | 3310 | [Carrito-San-Marcos](Carrito-San-Marcos/) |
| Productos | 8085 | 3311 | [Productos-San-Marcos](Productos-San-Marcos/) |

## Iniciar un microservicio

Entra a la carpeta del servicio que necesitas iniciar. Copia `.env.example` a `.env`, completa sus valores locales y ejecuta:

```powershell
docker compose up --build -d
docker compose ps
```

Por ejemplo, para Citas:

```powershell
cd Citas-San-Marcos
Copy-Item .env.example .env
docker compose up --build -d
```

Cada microservicio se puede iniciar y detener por separado con `docker compose down`. El servicio Auth y su base de datos están en su propio proyecto.
