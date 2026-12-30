# API REST de Suscripciones

API REST desarrollada con **Java 21 y Spring Boot** para administrar
suscripciones. Permite registrar, consultar y renovar suscripciones,
aplicando validaciones, persistencia en MySQL y manejo global de
excepciones.

## Tecnologías utilizadas

-   Java 21
-   Spring Boot
-   Spring Web
-   Spring Data JPA
-   Hibernate
-   MySQL 8
-   Maven
-   Jakarta Validation
-   Postman
-   Git y GitHub

## Arquitectura del proyecto

El proyecto utiliza una arquitectura por capas para separar
responsabilidades y facilitar el mantenimiento del código.

``` text
suscripciones/
├── src/
│   ├── main/
│   │   ├── java/com/inndata22/suscripciones/
│   │   │   ├── controller/
│   │   │   │   └── SuscripcionController.java
│   │   │   ├── dto/
│   │   │   │   ├── SuscripcionRequest.java
│   │   │   │   └── SuscripcionResponse.java
│   │   │   ├── entity/
│   │   │   │   └── Suscripcion.java
│   │   │   ├── repository/
│   │   │   │   └── SuscripcionRepository.java
│   │   │   ├── service/
│   │   │   │   └── SuscripcionService.java
│   │   │   ├── exception/
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   ├── SuscripcionNoEncontradaException.java
│   │   │   │   └── SuscripcionInactivaException.java
│   │   │   └── SuscripcionesApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Funcionalidades

-   Registrar nuevas suscripciones.
-   Consultar todas las suscripciones.
-   Buscar una suscripción mediante su código.
-   Renovar suscripciones activas.
-   Validar los datos recibidos mediante DTOs.
-   Consultar suscripciones mediante métodos de Spring Data JPA.
-   Realizar consultas personalizadas con JPQL.
-   Manejar excepciones de forma centralizada.
-   Persistir información en una base de datos MySQL.

## Modelo de datos

La aplicación utiliza una tabla llamada `suscripcion`.

  Campo              Tipo            Descripción
  ------------------ --------------- -------------------------------
  `id_suscripcion`   BIGINT          Identificador autoincremental
  `codigo`           VARCHAR(50)     Código único de suscripción
  `titular`          VARCHAR(150)    Nombre del titular
  `precio_mensual`   DECIMAL(12,2)   Precio mensual
  `fecha_alta`       DATETIME        Fecha de alta o renovación
  `activa`           BOOLEAN         Estado de la suscripción

## Configuración de la base de datos

### 1. Crear la base de datos

Ejecuta el siguiente script en MySQL:

``` sql
CREATE DATABASE db_suscripciones;

USE db_suscripciones;

CREATE TABLE suscripcion (
    id_suscripcion INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50) NOT NULL UNIQUE,
    titular VARCHAR(150) NOT NULL,
    precio_mensual DECIMAL(12,2) NOT NULL,
    fecha_alta DATETIME NOT NULL,
    activa BOOLEAN NOT NULL
);
```

### 2. Configurar la conexión

Configura las credenciales de MySQL en
`src/main/resources/application.properties`.

Ejemplo utilizando variables de entorno:

``` properties
spring.application.name=suscripciones

spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/db_suscripciones}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

Define `DB_PASSWORD` con la contraseña de tu usuario de MySQL antes de
iniciar la aplicación.


## Instalación y ejecución

### Requisitos previos

-   JDK 21.
-   MySQL 8 o compatible.
-   Maven o Maven Wrapper.
-   Git.

### 1. Clonar el repositorio

``` bash
git clone https://github.com/Jeryn61297/APISuscripciones
```

### 2. Entrar al proyecto

``` bash
cd suscripciones
```

### 3. Configurar la base de datos

Crea `db_suscripciones`, ejecuta el script SQL y configura las variables
de conexión.

### 4. Ejecutar la aplicación

En Windows PowerShell:

``` powershell
$env:DB_PASSWORD="tu_contraseña"
.\mvnw.cmd spring-boot:run
```

La aplicación estará disponible en:

`http://localhost:8080`


## Pruebas

Las pruebas funcionales de los endpoints se realizaron mediante Postman.
Se verificaron escenarios exitosos y de error:

-   Consulta general y búsqueda por código.
-   Registro de suscripciones.
-   Validación de campos obligatorios.
-   Rechazo de precios inválidos.
-   Detección de códigos duplicados.
-   Renovación de suscripciones activas.
-   Rechazo de renovación de suscripciones inactivas.
-   Manejo global de excepciones.
-   Persistencia de información en MySQL.

## Endpoints de la API
La ruta base es:

`/api/suscripciones`

## ----- PRUEBAS DE LOS ENDPOINTS -------

## -----> CONSULTAR TODAS LAS SUSCRIPCIONES
METODO: GET
URL: http://localhost:8080/api/suscripciones
RESULTADO: 200 OK

[
    {
        "idSuscripcion": 1,
        "codigo": "SUS1226001",
        "titular": "Viviana Sanchez",
        "precioMensual": 99.90,
        "fechaAlta": "2026-12-26T00:00:00",
        "activa": true
    },
    {
        "idSuscripcion": 2,
        "codigo": "SUS1226002",
        "titular": "Rachel Jimenez",
        "precioMensual": 99.90,
        "fechaAlta": "2026-12-26T02:21:00",
        "activa": true
    }
]

## -----> CONSULTAR UNA SUSCRIPCION POR CODIGO
METODO: GET
URL: http://localhost:8080/api/suscripciones/SUS1226006
RESULTADO: 200 OK

{
    "idSuscripcion": 6,
    "codigo": "SUS1226006",
    "titular": "Diana Lopez",
    "precioMensual": 49.00,
    "fechaAlta": "2026-12-27T16:03:00",
    "activa": false
}

## -----> CONSULTAR UNA SUSCRIPCION CON CODIGO INEXISTENTE
METODO: GET
URL: http://localhost:8080/api/suscripciones/SUS1226048
RESULTADO: 404 Not Found

{
    "fecha": "2026-12-29T14:55:58.6554624",
    "status": 404,
    "error": "Not Found",
    "mensaje": "No existe la suscripcion con codigo: SUS1226048",
    "ruta": "/api/suscripciones/SUS1226048"
}

## -----> REGISTRAR UNA SUSCRIPCION
METODO: POST
URL: http://localhost:8080/api/suscripciones
Body > raw > JSON:
{
    "codigo": "SUS1226012",
    "titular": "Nubia Orozco",
    "precioMensual": 159.99,
    "activa": true
}

RESULTADO: 201 CREATED

{
    "idSuscripcion": 13,
    "codigo": "SUS1226012",
    "titular": "Nubia Orozco",
    "precioMensual": 159.99,
    "fechaAlta": "2026-12-29T14:59:55.3660515",
    "activa": true
}

## -----> REGISTRAR UNA SUSCRIPCION CON CAMPOS VACIOS
METODO: POST
URL: http://localhost:8080/api/suscripciones
Body > raw > JSON:
{
    "codigo": "SUS1226014",
    "titular": "",
    "precioMensual": 159.99,
    "activa": 
}

RESULTADO: 500 Internal Server Error

{
    "fecha": "2026-12-29T15:11:38.4270451",
    "status": 500,
    "error": "Internal Server Error",
    "mensaje": "Ocurrio un error interno en el servidor.",
    "ruta": "/api/suscripciones"
}

## -----> REGISTRAR UNA SUSCRIPCION CON CODIGO DUPLICADO
METODO: POST
URL: http://localhost:8080/api/suscripciones
Body > raw > JSON:
{
    "codigo": "SUS1226012",
    "titular": "Senia Lopez",
    "precioMensual": 159.99,
    "activa": true
}

RESULTADO: 409 Conflict
 
{
    "fecha": "2026-12-29T15:14:56.1171434",
    "status": 409,
    "error": "Conflict",
    "mensaje": "No se pudo guardar el registro porque existe un conflicto con los datos.",
    "ruta": "/api/suscripciones"
}

## -----> RENOVAR UNA SUSCRIPCION
METODO: POST
URL: http://localhost:8080/api/suscripciones/SUS1226001/renovar
RESULTADO: 200 OK

{
    "idSuscripcion": 1,
    "codigo": "SUS1226001",
    "titular": "Viviana Sanchez",
    "precioMensual": 99.90,
    "fechaAlta": "2026-12-29T15:03:34.0446611",
    "activa": true
}

## -----> RENOVAR SUSCRIPCION INACTIVA
METODO: POST
URL: http://localhost:8080/api/suscripciones/SUS1226003/renovar
RESULTADO: 409 Conflict

{
    "fecha": "2026-12-29T15:06:08.8831246",
    "status": 409,
    "error": "Conflict",
    "mensaje": "No se puede renovar una suscripcion inactiva: SUS1226003",
    "ruta": "/api/suscripciones/SUS1226003/renovar"
}

## -----> VERIFICAR PERSISTENCIA EN MYSQL
SELECT * FROM suscripciones;
OK

## Validaciones

La API implementa validaciones mediante Jakarta Validation.

  Campo             Validación
  ----------------- -------------------------------------
  `codigo`          Obligatorio y máximo 50 caracteres
  `titular`         Obligatorio y máximo 150 caracteres
  `precioMensual`   Obligatorio y mayor que cero
  `activa`          Obligatorio

Las validaciones se ejecutan mediante `@Valid` en el controlador.

## Manejo global de excepciones

Se implementó `GlobalExceptionHandler` utilizando
`@RestControllerAdvice` para centralizar el tratamiento de errores.

  Código HTTP   Descripción
  ------------- -------------------------------------
  200           Solicitud procesada correctamente
  201           Recurso creado correctamente
  400           Error de validación
  404           Suscripción no encontrada
  409           Conflicto con el estado o los datos
  500           Error interno del servidor

Las respuestas de error incluyen información como fecha, código de
estado, mensaje y ruta de la petición.

## Consultas con Spring Data JPA

El repositorio implementa operaciones adicionales:

-   `findByCodigo(String codigo)`: búsqueda por código.
-   `findByFechaAltaBetween(...)`: búsqueda por intervalo de fechas con
    paginación.
-   `buscarActivasConPrecioMayor(...)`: consulta personalizada mediante
    JPQL para suscripciones activas con un precio superior al indicado.



## Generación del archivo JAR

Para limpiar, ejecutar las pruebas automatizadas y generar el paquete:

**Windows PowerShell:**

``` powershell
.\mvnw.cmd clean package
```

El archivo ejecutable se genera dentro de `target/`.

Para ejecutar el JAR (ajusta el nombre si la versión de tu `pom.xml` es
diferente):

``` powershell
$env:DB_PASSWORD="tu_contraseña"
java -jar target/suscripciones-0.0.1-SNAPSHOT.jar
```

## Autor: JESUS KARYN

**Desarrollo:** Proyecto de práctica de desarrollo backend con Java y
Spring Boot.

**Objetivo:** Implementar una API REST aplicando arquitectura por capas,
programación orientada a objetos, persistencia de datos, validaciones y
manejo de excepciones.

------------------------------------------------------------------------

*Proyecto desarrollado con Java 21, Spring Boot y MySQL.*
