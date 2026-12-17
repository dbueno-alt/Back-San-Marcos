# Pruebas API con Postman

Importa la colección y el entorno de esta carpeta en Postman. Completa correo y contraseña de cuentas existentes de los roles USER y ADMIN; no guardes credenciales reales en Git. Selecciona el entorno antes de ejecutar solicitudes.

## Orden sugerido

1. Auth - Login USER.
2. Auth - Renovar tokens.
3. Auth - Rechazar refresh token ya utilizado (401).
4. Citas - Crear cita válida, listar citas propias, actualizar y archivar.
5. Consultar historial archivado.
6. Ejecutar el rechazo de acceso administrativo con USER.
7. Auth - Login ADMIN y listar citas administrativas.
8. Ejecutar Validación - Rechazar cita incompleta (400).

La fecha de la cita válida se calcula para el día siguiente al enviar la solicitud. La colección guarda los tokens y el ID devuelto en el entorno. Para repetir el flujo, vuelve a iniciar sesión y crea una cita nueva.

Los resultados esperados aparecen en los nombres de las solicitudes y en las pruebas de cada respuesta. Este archivo es una guía de ejecución; las respuestas reales deben obtenerse con los servicios y la base de datos levantados.
