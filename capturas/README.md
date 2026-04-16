# Capturas de Pantalla

Esta carpeta contiene las capturas de pantalla de la aplicación `mvc-productos`
que documentan visualmente las funcionalidades implementadas y cubren los
**checkpoints de verificación** del laboratorio.

## Listado de capturas

| Archivo                     | Describe                                                  |
|-----------------------------|-----------------------------------------------------------|
| `01-login.png`              | Pantalla de inicio de sesión.                             |
| `02-login-error.png`        | Credenciales incorrectas: mensaje de error visible.       |
| `03-lista-productos.png`    | Listado principal tras iniciar sesión como admin.         |
| `04-formulario-nuevo.png`   | Formulario vacío para crear un producto.                  |
| `05-validaciones.png`       | Errores de validación por campo con repoblación de datos. |
| `06-idioma-ingles.png`      | Interfaz traducida al inglés mediante el selector i18n.   |
| `07-editar-producto.png`    | Formulario de edición con datos precargados.              |

## Checkpoints cubiertos

| Checkpoint del laboratorio                                          | Evidencia              |
|---------------------------------------------------------------------|------------------------|
| Paso 1 — Acceso sin sesión redirige a `/login`                      | `01-login.png`         |
| Paso 1 — Credenciales incorrectas muestran mensaje de error         | `02-login-error.png`   |
| Paso 1 — Usuario visible en encabezado tras login                   | `03-lista-productos.png` |
| Paso 2 — Validaciones con retroalimentación por campo               | `05-validaciones.png`  |
| Paso 3 — Cambio de idioma ES ↔ EN persistido en sesión              | `06-idioma-ingles.png` |
