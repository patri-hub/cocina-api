# Cocina API

API REST desarrollada con **Java 21** y **Spring Boot** para consultar y filtrar platos y bebidas según preferencias o alérgenos (gluten, lactosa y vegetariano).

## Stack y estructura

- **Java 21** y **Spring Boot** (puerto '8081')
- Arquitectura por capas: 'CocinaController' (endpoints REST), 'CocinaService' (lógica de búsqueda y filtrado con Streams) y modelos inmutables con 'record' ('Plato', 'Bebida').

## Endpoints

| Método | Ruta | Descripción |
| :--- | :--- | :--- |
| GET | '/platos' | Lista todos los platos o filtra con '?sinGluten', '?vegetariano', '?sinLactosa'. |
| GET | '/platos/{numero}' | Devuelve un plato por su número ('200 OK') o '404 Not Found' si no existe. |
| GET | '/bebidas' | Lista todas las bebidas o filtra con '?sinGluten', '?sinLactosa'. |
| GET | '/bebidas/{numero}' | Devuelve una bebida por su número ('200 OK') o '404 Not Found' si no existe. |

## Ejemplos de uso

- Platos sin gluten y vegetarianos: 'GET http://localhost:8081/platos?sinGluten=true&vegetariano=true'
- Bebidas sin lactosa: 'GET http://localhost:8081/bebidas?sinLactosa=true'






