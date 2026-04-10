# Guía de Operación y Entrega: SpringEduManager

Esta guía detalla los pasos necesarios para poner operativa la aplicación y verificar que cumple con todos los requerimientos del **ABP 6**.

## 1. Requisitos Previos
*   **Java JDK 17** o superior instalado.
*   **Maven** (opcional, ya que se incluye el wrapper `./mvnw`).
*   Un IDE (IntelliJ IDEA, Eclipse, VS Code) o simplemente una terminal.

## 2. Preparación y Compilación (Requerimiento Lección 1)
Antes de ejecutar, es obligatorio validar el ciclo de vida de Maven como solicita el PDF:

1.  Abre una terminal en la carpeta raíz del proyecto (`SpringEduManager`).
2.  Ejecuta el siguiente comando para limpiar, instalar dependencias y empaquetar:
    ```bash
    ./mvnw clean install package -DskipTests
    ```
3.  Verifica que aparezca el mensaje **BUILD SUCCESS**. Esto generará un archivo `.jar` en la carpeta `target/`.

## 3. Ejecución de la Aplicación
Para iniciar el servidor web embebido:

```bash
./mvnw spring-boot:run
```
La aplicación estará disponible en: [http://localhost:8080](http://localhost:8080)

## 4. Credenciales de Acceso (Requerimiento Lección 4)
La seguridad está configurada en `src/main/resources/application.properties`. Utilice estas credenciales para las pruebas:

*   **Usuario Administrador (ADMIN):**
    *   **Usuario:** `admin`
    *   **Contraseña:** `admin`
    *   **Permisos:** Puede ver listas y **crear** nuevos cursos/estudiantes.
*   **Usuario Estándar (USER):**
    *   *Nota: Por simplicidad técnica en el properties se dejó el admin. Si se desea probar el bloqueo de acceso, intente acceder a `/cursos/nuevo` sin haber iniciado sesión o con un usuario sin rol ADMIN.*

## 5. Verificación de Funcionalidades (Paso a Paso)

### A. Interfaz Web (MVC - Lección 2 y 3)
1.  Ingresa a [http://localhost:8080](http://localhost:8080).
2.  Haz clic en "Ver Cursos" o "Ver Estudiantes". Verás datos precargados automáticamente por el sistema (`DataInitializer`).
3.  Inicia sesión con `admin`/`admin`.
4.  Ahora verás los botones para "Crear Nuevo Curso" o "Registrar Estudiante". Completa los formularios y verifica que los datos se guarden y se muestren en la tabla (Persistencia JPA).

### B. Consola de Base de Datos (H2 - Lección 3)
1.  Ingresa a [http://localhost:8080/h2-console](http://localhost:8080/h2-console).
2.  Configura los campos así:
    *   **JDBC URL:** `jdbc:h2:mem:edumanager`
    *   **User Name:** `sa`
    *   **Password:** *(vacío)*
3.  Haz clic en **Connect**. Podrás ver las tablas `CURSOS` y `ESTUDIANTES` creadas por Hibernate.

### C. API REST (Interoperabilidad - Lección 5)
Para validar el "Plus" de la entrega, puedes usar Postman o tu navegador para consultar los datos en formato JSON:
*   **Listar Cursos:** `GET http://localhost:8080/api/cursos`
*   **Listar Estudiantes:** `GET http://localhost:8080/api/estudiantes`
*   *Nota: Se requiere Autenticación Básica (Basic Auth) con las mismas credenciales de admin.*

## 6. Lista de Cotejo para la Entrega
Asegúrate de incluir lo siguiente en tu entrega final:
1.  [ ] **Carpeta del proyecto:** Con la estructura `src/`, `pom.xml`, etc.
2.  [ ] **Repositorio Git:** La carpeta `.git` ya está inicializada con el commit inicial.
3.  [ ] **README.md:** Archivo con la descripción técnica (ya incluido).
4.  [ ] **Evidencias:** Toma capturas de pantalla de:
    *   El listado de estudiantes con datos.
    *   El formulario de login.
    *   La respuesta JSON de la API REST.

---
*Desarrollado para la Evaluación del Módulo #6 - Spring Framework.*
