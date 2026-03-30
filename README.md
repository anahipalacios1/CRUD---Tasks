# Task Management API - Spring Boot

## Descripción

API REST para la gestión de tareas que permite realizar operaciones CRUD completas. Incluye paginación, ordenamiento y filtrado por categoría. El proyecto está desarrollado siguiendo una arquitectura en capas y buenas prácticas de desarrollo backend con Spring Boot.

## Tecnologías

* Java 17+
* Spring Boot
* Spring Data JPA
* MySQL
* JPA / Hibernate
* Maven

## Configuración

### Base de datos

CREATE DATABASE crudtask;

### application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/crudtask
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

## Ejecución

mvn spring-boot:run

## Endpoints

### GET /tasks/tasks

Obtiene la lista de tareas con paginación, ordenamiento y filtro opcional.

Parámetros opcionales:

- page: número de página (default 0)
- size: cantidad de registros por página
- sortBy: campo de ordenamiento
- order: asc o desc
- category: filtrar por categoría

Ejemplo:

GET /tasks/tasks?page=0&size=5&sortBy=title&order=asc

### POST /tasks/tasks

Crea una nueva tarea.

{
  "title": "Estudiar Spring Boot",
  "description": "Repasar paginación y filtros",
  "category": "study",
  "completed": false
}

### PUT /tasks/tasks/{id}

Actualiza una tarea existente.

### DELETE /tasks/tasks/{id}

Elimina una tarea por ID.

## Modelo de datos

Ejemplo de objeto Task:

{
  "title": "Estudiar Spring Boot",
  "description": "Repasar paginación y filtros",
  "category": "study",
  "completed": false
}

## Arquitectura

* controller: manejo de requests HTTP
* service: lógica de negocio
* repository: acceso a datos
* model: entidades
* dto: transferencia de datos

## Funcionalidades

* CRUD completo de tareas
* Paginación
* Ordenamiento dinámico
* Filtro por categoría

## Estado

Proyecto funcional, ideal como práctica de backend con Spring Boot y base para futuras mejoras.
