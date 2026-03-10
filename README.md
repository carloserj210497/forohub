# ForoHub API

ForoHub es una API REST desarrollada con **Spring Boot** que permite gestionar tópicos de un foro.  
Incluye autenticación mediante **JWT**, persistencia con **PostgreSQL** y un CRUD completo de tópicos.

## Funcionalidades

- Autenticación de usuarios con JWT
- Crear tópicos
- Listar tópicos
- Actualizar tópicos
- Eliminar tópicos
- Validación de datos
- Persistencia en PostgreSQL
- Seguridad con Spring Security

## Endpoints principales

### Autenticación

POST `/auth`

Body:

```json
{
  "email": "carlos@correo.com",
  "password": "123456"
}

Respuesta 
JWT TOKEN
Authorization: Bearer TOKEN

{
  "titulo": "Problema con Spring Security",
  "mensaje": "No entiendo cómo funciona JWT",
  "curso": "Spring Boot",
  "usuarioId": 1
}
