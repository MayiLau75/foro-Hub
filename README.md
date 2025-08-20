# 🧠 Challenge - ForoHub - ONE

API REST desarrollada en Java con Spring Boot que simula la lógica de un foro, permitiendo gestionar tópicos de discusión mediante operaciones CRUD.

Esta API forma parte del Challenge del programa **ONE (Oracle Next Education)** de Alura Latam y Oracle, cuyo objetivo es construir una solución backend segura y funcional que implemente autenticación, validaciones de negocio y persistencia de datos siguiendo buenas prácticas REST.

El consumo de la API puede realizarse mediante herramientas como **Insomnia**, **Postman** o a través de la interfaz generada por **SpringDoc** para pruebas y documentación.

> El proyecto simula la API de un foro web donde usuarios pueden iniciar sesión, crear, editar y cerrar tópicos de discusión relacionados a cursos.

---

## 🚀 Funcionalidades principales

A través de herramientas como **Insomnia** o **Swagger (SpringDoc)**, podrás:

- ✅ Iniciar sesión con credenciales válidas y recibir un token JWT.
- ✅ Crear nuevos tópicos en el sistema.
- ✅ Consultar un tópico por su ID.
- ✅ Listar todos los tópicos activos (con paginación).
- ✅ Actualizar un tópico (solo si se encuentra activo).
- ✅ Cerrar un tópico marcándolo como resuelto (eliminación lógica)
- ✅ Eliminar un tópico de forma definitiva (cuando lo elimina el propio autor).

---

## 🛠️ Tecnologías utilizadas

- Java 17  
- Spring Boot  
- Spring Data JPA  
- Derived Queries  
- Spring Security  
- Flyway (versionamiento de la base de datos)  
- Lombok (para simplificar el código)  
- MySQL  
- Maven (gestión de dependencias)  
- Auth0 (para la firma del token JWT)  
- SpringDoc OpenAPI (para la documentación interactiva)

---

## ⚙️ Requisitos de configuración

Para ejecutar el proyecto necesitas:

- Tener Java 17 instalado.
- Tener MySQL en ejecución y la base de datos creada.
- Definir las siguientes variables de entorno (o configurarlas directamente en tu `application.properties`):

```properties
spring.datasource.username=${USUARIO_MYSQL}
spring.datasource.password=${DB_PASWORD_MYSQL}
api.security.token.secret=${JWT_SECRET}
```

Estas variables son utilizadas para establecer la conexión con la base de datos y firmar los tokens JWT.

---

## 📦 Estructura general del proyecto

- **controller/**: Maneja las rutas de autenticación y operaciones CRUD de tópicos.
- **domain/**: Contiene entidades JPA, DTOs y repositorios relacionados al dominio (Curso, Perfil, Tópico, Usuario).
- **infra/**:
  - `security/`: Lógica de seguridad (filtros, JWT, configuración).
  - `exceptions/`: Manejo de errores personalizados.
  - `springdoc/`: Configuración de la documentación Swagger.
- **util/**: Funciones auxiliares como el generador de hash con BCrypt.

---

## 📘 Documentación interactiva (Swagger UI)

Una vez corras la aplicación, puedes acceder a la documentación de los endpoints en:

📍 [`http://localhost:8080/swagger-ui.html`](http://localhost:8080/swagger-ui.html)


