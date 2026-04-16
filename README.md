# mvc-productos — Post-Contenido 2 (Unidad 6)

Aplicación web **Java EE** construida con el patrón **MVC** usando **JSP + Servlets**.
Extiende el CRUD de productos del Post-Contenido 1 añadiendo:

- 🔐 **Autenticación con `HttpSession`** y protección de rutas.
- ✅ **Validaciones del lado servidor** con retroalimentación por campo.
- 🌐 **Internacionalización (i18n)** con `ResourceBundle` para Español / Inglés.
- 🎛️ **Selector de idioma persistido en sesión**.

---

## 📋 Tabla de Contenidos

- [Tecnologías](#-tecnologías)
- [Prerrequisitos](#-prerrequisitos)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Cómo Ejecutar](#-cómo-ejecutar)
- [Credenciales de Prueba](#-credenciales-de-prueba)
- [Funcionalidades Implementadas](#-funcionalidades-implementadas)
- [Capturas de Pantalla](#-capturas-de-pantalla)
- [Flujo de la Aplicación](#-flujo-de-la-aplicación)
- [Commits Sugeridos](#-commits-sugeridos)

---

## 🛠 Tecnologías

| Componente          | Versión     |
|---------------------|-------------|
| Java                | 11+         |
| Servlet API         | 4.0.1       |
| JSP API             | 2.3.3       |
| JSTL                | 1.2         |
| Maven               | 3.6+        |
| Apache Tomcat       | 9.0.x       |

---

## ✅ Prerrequisitos

- JDK 11 o superior instalado (`java -version`).
- Maven 3.6+ instalado (`mvn -version`).
- Apache Tomcat 9.x (u otro contenedor compatible con Servlet 4.0).
- IDE recomendado: **IntelliJ IDEA** o **Eclipse for Enterprise Java Developers**.

---

## 📁 Estructura del Proyecto

```
mvc-productos/
├── pom.xml
├── README.md
├── .gitignore
├── capturas/
│   ├── 01-login.png
│   ├── 02-login-error.png
│   ├── 03-lista-productos.png
│   ├── 04-formulario-nuevo.png
│   ├── 05-validaciones.png
│   ├── 06-idioma-ingles.png
│   └── 07-editar-producto.png
└── src/
    └── main/
        ├── java/com/universidad/mvc/
        │   ├── model/
        │   │   ├── Producto.java
        │   │   └── Usuario.java
        │   ├── dao/
        │   │   └── ProductoDAO.java
        │   ├── service/
        │   │   ├── ProductoService.java
        │   │   └── UsuarioService.java
        │   └── controller/
        │       ├── HomeServlet.java
        │       ├── LoginServlet.java
        │       ├── LogoutServlet.java
        │       ├── IdiomaServlet.java
        │       └── ProductoServlet.java
        ├── resources/
        │   ├── messages.properties        (inglés — por defecto)
        │   └── messages_es.properties     (español)
        └── webapp/
            ├── index.jsp
            ├── WEB-INF/
            │   ├── web.xml
            │   └── views/
            │       ├── login.jsp
            │       ├── lista.jsp
            │       └── formulario.jsp
            └── assets/css/
                └── styles.css
```

**Separación por capas (MVC):**

| Capa           | Paquete / Carpeta              | Responsabilidad                                       |
|----------------|--------------------------------|-------------------------------------------------------|
| **Model**      | `com.universidad.mvc.model`    | POJOs de dominio: `Producto`, `Usuario`.              |
| **DAO**        | `com.universidad.mvc.dao`      | Persistencia en memoria (thread-safe).                |
| **Service**    | `com.universidad.mvc.service`  | Lógica de negocio y autenticación.                    |
| **Controller** | `com.universidad.mvc.controller` | Servlets que procesan peticiones HTTP.              |
| **View**       | `WEB-INF/views/*.jsp`          | JSP con JSTL + EL. **Sin scriptlets** en los views.   |

---

## 🚀 Cómo Ejecutar

### Opción A — Importar en IntelliJ IDEA (recomendada)

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/GaoaCorp/Ordonez_Aguilar_U6_PostContenido_2_web.git
   cd apellido-post2-u6
   ```

2. **Abrir el proyecto** en IntelliJ IDEA (`File → Open`) y seleccionar la carpeta raíz.
   Maven importará las dependencias automáticamente.

3. **Configurar Tomcat:**
   - `Run → Edit Configurations → + → Tomcat Server → Local`.
   - Pestaña **Deployment** → `+ → Artifact` → seleccionar `mvc-productos:war exploded`.
   - En **Application context** poner `/mvc-productos`.

4. **Ejecutar** (`Shift + F10`). El navegador abrirá:
   ```
   http://localhost:8080/mvc-productos/
   ```

### Opción B — Línea de comandos (Maven + Tomcat manual)

1. **Compilar el WAR:**
   ```bash
   mvn clean package
   ```
   Se genera `target/mvc-productos.war`.

2. **Desplegar en Tomcat:**
   ```bash
   cp target/mvc-productos.war $CATALINA_HOME/webapps/
   $CATALINA_HOME/bin/startup.sh       # Linux / macOS
   $CATALINA_HOME\bin\startup.bat      # Windows
   ```

3. **Acceder a:**
   ```
   http://localhost:8080/mvc-productos/
   ```

---

## 🔑 Credenciales de Prueba

| Usuario  | Contraseña  | Rol     | Permisos                                |
|----------|-------------|---------|-----------------------------------------|
| `admin`  | `Admin123!` | ADMIN   | Crear, editar, **eliminar** productos.  |
| `viewer` | `View456!`  | VIEWER  | Ver lista, crear y editar (no elimina). |

> Las credenciales se definen en memoria en `UsuarioService.java`.
> En producción deberían almacenarse en una base de datos con hash (BCrypt / Argon2).

---

## ✨ Funcionalidades Implementadas

### 1. Autenticación con `HttpSession`
- Formulario de login (`GET /login`) y procesamiento de credenciales (`POST /login`).
- El usuario autenticado se guarda como atributo de sesión `usuarioActual`.
- Tiempo de inactividad máximo: **30 minutos**.
- Cierre de sesión mediante `/logout` (invalida la sesión).
- **Protección de rutas**: todo acceso a `/productos` sin sesión activa redirige a `/login`.
- El nombre del usuario y su rol se muestran en el encabezado de la vista.

### 2. CRUD Completo de Productos
- **Listar** productos (`GET /productos`).
- **Crear** producto (`GET /productos?accion=nuevo` y `POST /productos`).
- **Editar** producto (`GET /productos?accion=editar&id=N`).
- **Eliminar** producto (`GET /productos?accion=eliminar&id=N`), con confirmación JS.
  → Solo usuarios con rol **ADMIN** ven el botón y pueden ejecutar la acción.
- Datos en memoria (`ProductoDAO` singleton thread-safe) precargados con 4 productos.

### 3. Validaciones del Lado Servidor
Implementadas en `ProductoServlet#validar(...)`:

| Campo      | Reglas                                                        |
|------------|---------------------------------------------------------------|
| `nombre`   | Obligatorio. Máximo 100 caracteres.                           |
| `precio`   | Obligatorio. Numérico (`Double`). Mayor o igual a 0.          |
| `stock`    | Obligatorio. Entero (`int`). Mayor o igual a 0.               |

Comportamiento ante error:
- El servlet **no guarda** el producto.
- **Repobla** el formulario con los valores ingresados por el usuario.
- Muestra un **mensaje por campo** junto al input afectado (clase CSS `campo-error`) y un
  resumen general (clase `alert-error`).

### 4. Internacionalización (i18n)
- Archivos de propiedades:
  - `messages.properties` → **Inglés** (bundle por defecto).
  - `messages_es.properties` → **Español**.
- Selector de idioma `/idioma?lang=es|en` (`IdiomaServlet`).
- El `Locale` se persiste en sesión (`sessionScope.locale`) y se propaga a todas las JSP
  mediante `<fmt:setLocale>` + `<fmt:setBundle basename="messages"/>`.
- Todos los textos visibles de la interfaz (encabezados de tabla, botones, etiquetas de
  formulario, mensajes de éxito) provienen de los bundles.

### 5. Buenas prácticas de vistas
- **Sin scriptlets** (`<% ... %>`) en las JSP: solo JSTL (`c:`, `fmt:`) y EL (`${...}`).
- Escape de salidas con `<c:out>` para prevenir **XSS**.
- URLs construidas con `<c:url>` para respetar el context-path.
- CSS separado en `assets/css/styles.css`.

---

## 📸 Capturas de Pantalla

### 1. Pantalla de Login
Pantalla inicial. Acceso directo a `/productos` sin sesión redirige aquí.

![Login](./capturas/01-login.png)

### 2. Error de Credenciales
Con credenciales incorrectas el servidor hace _forward_ de vuelta al login mostrando
el mensaje de error y repoblando el campo de usuario.

![Login con error](./capturas/02-login-error.png)

### 3. Listado de Productos (sesión iniciada como admin)
Muestra el usuario y rol en la topbar, selector de idioma, botón **+ Nuevo Producto**,
mensaje de éxito tras guardar, y las acciones **Editar / Eliminar** por fila.

![Listado de productos](./capturas/03-lista-productos.png)

### 4. Formulario de Nuevo Producto
Formulario vacío listo para captura. Todos los campos son validados del lado servidor.

![Formulario nuevo](./capturas/04-formulario-nuevo.png)

### 5. Validaciones con Retroalimentación por Campo
Enviar el formulario con nombre vacío, precio no numérico (`abc`) y stock negativo (`-5`)
muestra los **tres errores específicos** debajo de cada campo y **repobla** los valores
ingresados (la categoría "Periféricos" se mantiene).

![Validaciones](./capturas/05-validaciones.png)

### 6. Cambio de Idioma — Interfaz en Inglés
Al pulsar **EN** en el selector, todos los textos cambian al inglés y el `Locale` se
guarda en sesión. La navegación por otras páginas mantiene el idioma elegido.

![Inglés](./capturas/06-idioma-ingles.png)

### 7. Formulario de Edición
Al presionar **Editar** en una fila, el formulario se precarga con los datos del producto
seleccionado y el Servlet ejecuta `actualizar()` al enviar.

![Editar producto](./capturas/07-editar-producto.png)

> 📝 **Nota:** Las capturas fueron tomadas en un entorno de simulación usando los mismos
> estilos de la aplicación. Para la entrega final puedes reemplazarlas por capturas reales
> tomadas con el proyecto desplegado localmente en Tomcat 9.

---

## 🔄 Flujo de la Aplicación

```
┌──────────────┐      sin sesión       ┌──────────────┐
│  /productos  │──────────────────────▶│    /login    │
└──────┬───────┘                       └──────┬───────┘
       │ con sesión                           │ credenciales OK
       ▼                                      ▼
┌──────────────┐      click Nuevo      ┌──────────────┐
│  lista.jsp   │──────────────────────▶│formulario.jsp│
│              │   click Editar        │              │
│              │◀──────────────────────│              │
└──────┬───────┘      submit OK        └──────┬───────┘
       │                                      │
       │         redirect con mensaje         │
       │◀─────────────────────────────────────┘
       │
       │       submit con errores
       │      ┌───────────────────┐
       └─────▶│ forward a         │
              │ formulario.jsp    │
              │ con errores +     │
              │ valores repoblados│
              └───────────────────┘
```

---

## 📝 Commits Sugeridos

Historial recomendado (mínimo 3 commits descriptivos):

```bash
git commit -m "feat: estructura Maven y CRUD base de productos con patrón MVC"
git commit -m "feat: autenticación con HttpSession y protección de rutas"
git commit -m "feat: validaciones en servlet con retroalimentación por campo"
git commit -m "feat: i18n con ResourceBundle (ES/EN) y selector de idioma"
git commit -m "docs: README detallado y capturas del laboratorio"
```

---

## 👤 Autor

- **Nombre:** Gustavo Adolfo Ordoñez Aguilar
- **Programa:** Ingeniería de Sistemas
- **Asignatura:** Programación Web — Unidad 6: JSP con MVC
- **Institución:** Universidad de Santander (UDES)
- **Año:** 2026

---

## 📄 Licencia

Proyecto académico — Universidad de Santander (UDES) — Post-Contenido 2, Unidad 6.
