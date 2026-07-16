# EternaPiel - Ventas con Spring Boot (GA7-220501096-AA3-EV01)

Módulo de ventas de la tienda EternaPiel, codificado usando el
**framework Spring Boot**, sobre la misma tabla `ventas` de la base de
datos `lenceria_db` trabajada en las evidencias anteriores (EV01 con
Java plano + JDBC, EV02 con Servlets/JSP). Esta versión reemplaza el
DAO manual y los servlets por **Spring Data JPA** y **Spring MVC**,
con vistas en **Thymeleaf**.

## Requisitos previos

- Java 17 o superior.
- Maven (o usa el propio de tu IDE; NetBeans, IntelliJ y Eclipse ya lo
  traen integrado).
- MySQL corriendo, con la base de datos creada a partir de
  `lenceria_db.sql` (incluido en este ZIP).

## Cómo abrir el proyecto

Este es un proyecto **Maven estándar**, así que se abre igual en
cualquier IDE:

- **NetBeans**: File → Open Project → selecciona la carpeta
  `eternapiel-ventas-springboot` (NetBeans detecta el `pom.xml`
  automáticamente).
- **IntelliJ IDEA**: File → Open → selecciona la carpeta del proyecto.
- **Eclipse/STS**: File → Import → Maven → Existing Maven Projects.

## Configuración de la base de datos

Ajusta usuario/clave/puerto en
`src/main/resources/application.properties` si son distintos a los
del script `lenceria_db.sql` (por defecto: `lenceria_user` /
`lenceria123`).

## Ejecución

- Desde el IDE: ejecuta la clase `VentasApplication`
  (`com.eternapiel.ventas.VentasApplication`), que tiene el método
  `main`.
- Desde la terminal, dentro de la carpeta del proyecto:
  ```
  mvn spring-boot:run
  ```
- Abre el navegador en: `http://localhost:8080`
  (redirige automáticamente al listado de ventas en `/ventas`).

## Estructura del proyecto

```
eternapiel-ventas-springboot/
 ├── pom.xml
 ├── lenceria_db.sql
 └── src/main/
      ├── java/com/eternapiel/ventas/
      │    ├── VentasApplication.java      -> arranque de Spring Boot
      │    ├── modelo/Venta.java           -> entidad JPA
      │    ├── repositorio/VentaRepository.java -> Spring Data JPA
      │    ├── servicio/VentaService.java  (+Impl) -> logica de negocio
      │    └── controlador/
      │         ├── VentaController.java   -> CRUD web (listar/crear/editar/eliminar)
      │         └── InicioController.java  -> redirige "/" a "/ventas"
      └── resources/
           ├── application.properties      -> conexion a MySQL
           ├── templates/ventas/           -> vistas Thymeleaf (listar.html, formulario.html)
           └── static/css/estilos.css
```

## Qué cambia frente a las evidencias anteriores (uso del framework)

- **Sin DAO manual ni SQL escrito a mano**: `VentaRepository` extiende
  `JpaRepository`, y Spring Data JPA genera las consultas
  automáticamente (insertar, listar, buscar por id, eliminar).
- **Sin servlets ni JSP con scriptlets**: `VentaController` usa
  anotaciones de Spring MVC (`@GetMapping`, `@PostMapping`) y las
  vistas están en Thymeleaf, un motor de plantillas más moderno y
  seguro que JSP.
- **Inyección de dependencias**: el controlador recibe el servicio, y
  el servicio recibe el repositorio, por constructor — Spring arma
  todo el "cableado" automáticamente.
- **Validaciones declarativas**: las reglas de negocio (campos
  obligatorios, cantidades mínimas, etc.) se definen con anotaciones
  en la entidad (`@NotBlank`, `@Min`, `@DecimalMin`) en vez de
  validarlas a mano en el servlet.

## Estándares de codificación y comentarios

- Clases en PascalCase, métodos/variables en camelCase, paquetes en
  minúsculas.
- Cada clase y los métodos más relevantes tienen comentarios Javadoc
  explicando su propósito, tal como pide la guía.
- Separación clara en capas: modelo (entidad), repositorio, servicio y
  controlador.

## Control de versiones

Inicializa un repositorio Git para este proyecto (`git init`, commits
periódicos) y súbelo a GitHub/GitLab. Incluye el enlace del
repositorio en el archivo que envíes junto con la carpeta comprimida,
con el nombre NOMBRE_APELLIDO_AA3_EV01.
