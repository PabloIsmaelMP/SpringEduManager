# SpringEduManager

Desarrollo de aplicación web educativa en Java utilizando el ecosistema de Spring (Evaluación del Módulo #6).

## Etapas Implementadas

- **Etapa 1:** Gestor de proyectos Maven configurado con las dependencias necesarias (`web`, `data-jpa`, `security`, `h2`, `thymeleaf`). Ciclo de vida (`clean`, `install`, `package`) validado.
- **Etapa 2:** Framework Spring MVC implementado con entidades `Estudiante` y `Curso`, junto con controladores y vistas en HTML utilizando Thymeleaf.
- **Etapa 3:** Acceso a Datos con Spring Data JPA utilizando el patrón Repository-Service y persistiendo en una base de datos embebida (H2).
- **Etapa 4:** Control de acceso mediante Spring Security. Se configuró autenticación y autorización en memoria con roles `ADMIN` y `USER`. Las vistas de creación de recursos están restringidas a `ADMIN`.
- **Etapa 5:** Interoperabilidad garantizada a través de la exposición de una API RESTful (`/api/cursos` y `/api/estudiantes`) para realizar operaciones CRUD.

## Tecnologías Utilizadas

- **Lenguaje:** Java 17
- **Framework Core:** Spring Boot 3
- **Web / Frontend:** Spring MVC, REST Controllers, Thymeleaf (HTML)
- **Persistencia:** Spring Data JPA, H2 Database
- **Seguridad:** Spring Security

## Cómo Ejecutar el Proyecto

Para correr la aplicación, puedes utilizar el Wrapper de Maven incluido en el proyecto:

```bash
./mvnw spring-boot:run
```

### URLs Importantes

- **Aplicación Web:** http://localhost:8080/
- **Login:** http://localhost:8080/login
- **Consola H2:** http://localhost:8080/h2-console
  - **JDBC URL:** `jdbc:h2:mem:edumanager`
  - **Username:** `sa`
  - **Password:** *(dejar en blanco)*

### Usuarios de Prueba (Spring Security)

- **Administrador:** Usuario: `admin` / Contraseña: `admin` (Permite crear nuevos recursos).
- **Usuario Normal:** Usuario: `user` / Contraseña: `user` (Sólo permite lectura).

### Endpoints de API REST
- **Cursos:** `/api/cursos` (GET, POST, PUT, DELETE)
- **Estudiantes:** `/api/estudiantes` (GET, POST, PUT, DELETE)
