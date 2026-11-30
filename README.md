# Planificador de Tareas — Backend

API RESTful desarrollada con **Java** y **Spring Boot** para la gestión integral de tareas (creación, consulta, actualización y eliminación), con validaciones de negocio, manejo global de excepciones y persistencia en base de datos relacional mediante Spring Data JPA.

## Arquitectura del proyecto

El proyecto sigue una arquitectura por capas que separa las responsabilidades de exposición HTTP, lógica de negocio, acceso a datos y manejo de errores:

* `controller/TaskController.java`: Endpoints REST (`/api/tasks`) y configuración CORS.
* `service/TaskService.java`: Lógica de negocio y verificación de existencia.
* `repository/TaskRepository.java`: Interfaz `JpaRepository` para operaciones CRUD.
* `model/Task.java`: Entidad JPA y reglas de validación Bean Validation.
* `exception/GlobalExceptionHandler.java` y `ResourceNotFoundException.java`: Manejo centralizado de errores (`400`, `404`).
* `PlannerBackendApplication.java`: Punto de entrada de Spring Boot.

## Tecnologías utilizadas

* **Java 21** / **Spring Boot**
* **Spring Web** (API REST)
* **Spring Data JPA** / **Hibernate**
* **Jakarta Bean Validation** (`@NotBlank`, `@NotNull`, `@Size`, `@FutureOrPresent`)
* **MySQL** (`task_planner_db`)
* **Gradle** (gestión de dependencias y construcción)

## Requisitos previos

1. **JDK 21** instalado y configurado en `JAVA_HOME`.
2. **MySQL Server** en ejecución con la base de datos `task_planner_db` creada.
3. **Gradle** (o el wrapper incluido `./gradlew` / `gradlew.bat`).

## Configuración y ejecución

1. Configura la conexión a la base de datos en `src/main/resources/application.properties`:

   spring.application.name=Planner_Backend
   spring.datasource.url=jdbc:mysql://localhost:3306/task_planner_db
   spring.datasource.username=tu_usuario
   spring.datasource.password=tu_contraseña
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true

2. Compila y ejecuta la aplicación desde la carpeta del backend (`Planner_Backend`):
   * En Windows: `.\gradlew.bat bootRun`
   * En Linux / macOS: `./gradlew bootRun`

3. El servidor quedará disponible en `http://localhost:8080`.

## Endpoints de la API

Base URL: `/api/tasks`

| Método | Endpoint | Descripción | Código de éxito |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/tasks` | Obtiene la lista completa de tareas | `200 OK` |
| `GET` | `/api/tasks/{id}` | Obtiene una tarea específica por su ID | `200 OK` |
| `POST` | `/api/tasks` | Crea una nueva tarea tras validar sus campos | `201 Created` |
| `PUT` | `/api/tasks/{id}` | Actualiza los datos o el estado de una tarea existente | `200 OK` |
| `DELETE` | `/api/tasks/{id}` | Elimina una tarea por su ID | `204 No Content` |

### Ejemplo de cuerpo JSON (`POST` / `PUT`)

    {
      "name": "Implementar pruebas unitarias",
      "description": "Cubrir los métodos principales del servicio y controlador",
      "assignedTo": "Diego Moreno",
      "dueDate": "2026-12-15",
      "status": "EN PROCESO"
    }

### Reglas de validación

* **`name`:** Obligatorio, entre 9 y 120 caracteres.
* **`description`:** Obligatoria, entre 16 y 500 caracteres.
* **`assignedTo`:** Obligatorio, entre 9 y 100 caracteres.
* **`dueDate`:** Obligatoria, formato `YYYY-MM-DD`, igual o posterior a la fecha actual.
* **`status`:** Obligatorio (`POR HACER`, `EN PROCESO`, `REVISIÓN`, `HECHO`).

## Autor

**Diego Alejandro Moreno Aldana** — [GitHub](https://github.com/Diego1-1)
