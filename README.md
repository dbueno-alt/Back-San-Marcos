# Back San Marcos

API Spring Boot para registrar, consultar, editar y archivar citas de la Veterinaria San Marcos. Auth administra las cuentas; este servicio valida los JWT y gestiona las citas.

Este repositorio es un servicio desplegable independiente. Es propietario de los datos de citas en su base MySQL y no consulta las tablas de Auth; recibe la identidad y el rol mediante el JWT firmado por Auth.

## Requisitos

- Java 17 o superior.
- MySQL.
- El servicio Auth disponible para emitir los JWT.

## Configuración local

El servicio usa el puerto `8082` y su propia base `conecta_actividades`, separada de la base `conecta_auth` del servicio Auth. Puedes sobrescribir la conexión con `ACT_DB_URL`, `ACT_DB_USER` y `ACT_DB_PASSWORD`; por defecto usa MySQL local con el usuario `root` y contraseña vacía. Configura `JWT_SECRET` en el entorno local con el mismo valor que Auth. CORS usa `APP_CORS_ALLOWED_ORIGIN` y, por defecto, permite `http://localhost:5173`.

No guardar contraseñas ni el secreto JWT en archivos versionados.

## Ejecución en Windows

Desde esta carpeta, en PowerShell:

```text
.\mvnw.cmd spring-boot:run
```

## Entorno local con Docker Compose

Back se ejecuta con un contenedor MySQL y un volumen propios, separados de Auth. Desde esta carpeta:

```powershell
Copy-Item .env.example .env
```

Completa en `.env` `ACT_DB_PASSWORD`, `ACT_DB_ROOT_PASSWORD` y `JWT_SECRET`. El secreto JWT debe ser el mismo que configuraste en el `.env` de Auth. Si aún no generaste el secreto, puedes crear uno Base64 en PowerShell:

```powershell
$bytes = [byte[]]::new(64)
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
[Convert]::ToBase64String($bytes)
$rng.Dispose()
```

Levanta el servicio y su base independiente:

```powershell
docker compose up --build -d
docker compose ps
```

Back queda disponible en `http://localhost:8082` y su MySQL local en `127.0.0.1:3308`. Los datos persisten en el volumen `citas-mysql-data`. Auth y su base se levantan por separado desde su propio repositorio. Este Compose es para desarrollo local; no reutilices las credenciales locales en producción.

Para detener los contenedores sin borrar la base:

```powershell
docker compose down
```

## Endpoints principales

- `/api/v1/citas`: CRUD de las citas propias del usuario autenticado.
- `/api/v1/citas/historial`: historial archivado del usuario.
- `/api/v1/admin/citas`: listado administrativo y cambio de estado; requiere rol `ADMIN` o `RECEPCIONISTA`.

Swagger UI está disponible en `http://localhost:8082/swagger-ui/index.html`.

El perfil `prod` requiere `ACT_DB_URL`, `ACT_DB_USER`, `ACT_DB_PASSWORD`, `JWT_SECRET` y `APP_CORS_ALLOWED_ORIGIN`. Usa un usuario MySQL propio para este servicio. También limita el servicio a `127.0.0.1` para publicarlo mediante Nginx.

## Pruebas manuales de API

La colección Postman y un entorno local de ejemplo cubren autenticación, renovación y rotación de JWT, CRUD de citas, validación y restricciones por rol. Importa los archivos de [postman](postman/) y completa las credenciales locales antes de ejecutarlos.
