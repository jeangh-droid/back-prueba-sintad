# API REST - Gestión de Clientes

API REST desarrollada con **Spring Boot** para la gestión de clientes, implementando operaciones CRUD completas, validación de datos mediante Jakarta Validation y persistencia de información en PostgreSQL.

El proyecto fue desarrollado siguiendo una arquitectura por capas, aplicando buenas prácticas de desarrollo para mantener un código modular, reutilizable y fácil de mantener.

---

# Tabla de Contenido

- [Características](#-características)
- [Tecnologías utilizadas](#-tecnologías-utilizadas)
- [Arquitectura](#-arquitectura-del-proyecto)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Instalación](#-instalación)
- [Configuración](#-configuración)
- [Endpoints](#-endpoints)
- [Validaciones](#-validaciones)
- [Documentación Swagger](#-documentación-swagger)
- [Evidencias de funcionamiento](#-evidencias-de-funcionamiento)
- [Manejo de errores](#-manejo-de-errores)
- [Autor](#-autor)

---

# Características

- CRUD completo de clientes.
- Arquitectura en capas.
- Persistencia con Spring Data JPA.
- Base de datos PostgreSQL.
- Validación de datos con Jakarta Validation.
- Documentación automática con Swagger/OpenAPI.
- Mapeo entre entidades y DTO mediante ModelMapper.
- Manejo de excepciones utilizando códigos HTTP apropiados.

---

# Tecnologías utilizadas

| Tecnología | Versión |
|------------|----------|
| Java | 21 |
| Spring Boot | 4.x |
| Spring Web MVC | |
| Spring Data JPA | |
| PostgreSQL | |
| Maven | |
| ModelMapper | 3.2.6 |
| Lombok | |
| Jakarta Validation | |
| SpringDoc OpenAPI | 3.0.2 |

---

# Arquitectura del proyecto

El proyecto implementa una arquitectura en capas, donde cada componente tiene una responsabilidad específica.

```
Controller
      │
      ▼
 Service
      │
      ▼
Repository
      │
      ▼
 PostgreSQL
```

Esta arquitectura facilita la mantenibilidad, escalabilidad y reutilización del código.

---

# Estructura del proyecto

```
src
│
├── config
├── controllers
├── dtos
├── entities
├── repositories
├── servicesinterfaces
├── servicesimplements
├── exceptions
└── PruebaApplication.java
```

| Carpeta | Descripción |
|----------|-------------|
| controllers | Controladores REST |
| dtos | Objetos de transferencia de datos |
| entities | Entidades JPA |
| repositories | Acceso a datos |
| servicesinterfaces | Interfaces de servicios |
| servicesimplements | Implementación de la lógica de negocio |
| config | Configuración del proyecto |

---

# Instalación

## Clonar el repositorio

```bash
git clone https://github.com/usuario/prueba.git
```

Ingresar al proyecto

```bash
cd prueba
```

Compilar

```bash
mvn clean install
```

Ejecutar

```bash
mvn spring-boot:run
```

---

# Configuración

Configurar el archivo:

```properties
application.properties
```

Ejemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/prueba
spring.datasource.username=postgres
spring.datasource.password=123456

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true
```

---

# Endpoints

| Método | Endpoint | Descripción |
|----------|----------------|-------------------------|
| GET | /clientes | Lista todos los clientes |
| GET | /clientes/{id} | Obtiene un cliente por ID |
| POST | /clientes | Registra un cliente |
| PUT | /clientes/{id} | Actualiza un cliente |
| DELETE | /clientes/{id} | Elimina un cliente |

---

## Registrar cliente

```http
POST /clientes
```

```json
{
    "nombre":"Juan",
    "apellido":"Perez",
    "correo":"juan@gmail.com",
    "telefono":"987654321"
}
```

---

## Actualizar cliente

```http
PUT /clientes/{id}
```

```json
{
    "nombre":"Juan Carlos",
    "apellido":"Perez",
    "correo":"juancarlos@gmail.com",
    "telefono":"912345678",
    "estado":true
}
```

---

# Validaciones

Se implementan validaciones mediante **Jakarta Validation**.

| Campo | Restricción |
|---------|----------------------------|
| nombre | Obligatorio y máximo 50 caracteres |
| apellido | Obligatorio y máximo 50 caracteres |
| correo | Obligatorio y formato válido |
| telefono | Obligatorio y exactamente 9 dígitos |

Además, el servicio valida:

- Existencia del cliente.
- Correos duplicados.
- Datos obligatorios.
- Integridad de la información recibida.

---

# Documentación Swagger

La API cuenta con documentación automática utilizando **SpringDoc OpenAPI**, permitiendo visualizar los endpoints, DTOs y modelos utilizados.

<p align="center">
    <img src="images/swagger.png" width="950">
</p>

---

# Evidencias de funcionamiento

## Obtener todos los clientes

Consulta de todos los clientes registrados.

<p align="center">
    <img src="images/get_listar_clientes.png" width="950">
</p>

---

## Registrar cliente

Registro exitoso de un nuevo cliente.

<p align="center">
    <img src="images/post_crear_cliente.png" width="950">
</p>

### Verificación en PostgreSQL

Se verifica que el registro fue almacenado correctamente.

<p align="center">
    <img src="images/post_bd_muestra.png" width="950">
</p>

---

## Actualizar cliente

Actualización exitosa de la información de un cliente.

<p align="center">
    <img src="images/put_editar_cliente.png" width="950">
</p>

### Verificación en PostgreSQL

Comprobación de la actualización realizada.

<p align="center">
    <img src="images/put_bd_muestra.png" width="950">
</p>

---

## Eliminar cliente

Eliminación correcta del registro.

<p align="center">
    <img src="images/delete.png" width="950">
</p>

---

## Intento de eliminar un cliente inexistente

La API responde con un código HTTP adecuado cuando el recurso solicitado no existe.

<p align="center">
    <img src="images/delete_not_found.png" width="950">
</p>

---

# Validaciones implementadas

## Correo electrónico inválido

Validación del formato del correo electrónico.

<p align="center">
    <img src="images/post_formato_correo_incorrecto.png" width="950">
</p>

---

## Teléfono con cantidad incorrecta de dígitos

El número telefónico debe contener exactamente nueve dígitos.

<p align="center">
    <img src="images/post_error_digitos_telefono.png" width="950">
</p>

---

## Múltiples errores de validación (POST)

Validación simultánea de varios atributos obligatorios.

<p align="center">
    <img src="images/post_error_total_validacion_atributos.png" width="950">
</p>

---

## Error al actualizar por correo inválido

<p align="center">
    <img src="images/put_error_correo.png" width="950">
</p>

---

## Error al actualizar por teléfono inválido

<p align="center">
    <img src="images/put_error_digitos_telefono.png" width="950">
</p>

---

## Múltiples errores de validación (PUT)

<p align="center">
    <img src="images/put_error_total_validacion.png" width="950">
</p>

---

# Manejo de errores

La API utiliza códigos HTTP estandarizados para indicar el resultado de cada operación.

| Código | Descripción |
|---------|------------------------------|
| 200 | Operación exitosa |
| 201 | Recurso creado correctamente |
| 400 | Error de validación |
| 404 | Cliente no encontrado |
| 409 | Correo ya registrado |
| 500 | Error interno del servidor |

---

# Dependencias principales

- Spring Boot Web MVC
- Spring Data JPA
- PostgreSQL Driver
- Lombok
- Jakarta Validation
- ModelMapper
- SpringDoc OpenAPI

---

# Autor

Desarrollado como **Prueba Técnica Backend** utilizando Java, Spring Boot y PostgreSQL.

**Tecnologías principales:** Java 21 · Spring Boot · Spring Data JPA · PostgreSQL · Swagger · Maven