# Llanquihue Tour App

## Descripción

Aplicación desarrollada en Java para gestionar los servicios turísticos de la agencia **Llanquihue Tour**.

Este proyecto fue desarrollado utilizando los principios de la Programación Orientada a Objetos (POO) e incorpora:

- Encapsulamiento.
- Composición.
- Herencia.
- Polimorfismo.
- Organización por paquetes.
- Uso de colecciones (`ArrayList` y `List`).

## Estructura del Proyecto

```
LlanquihueTourApp
│
├── src
│   └── main
│       ├── java
│       │   ├── data
│       │   ├── model
│       │   ├── service
│       │   ├── ui
│       │   └── util
│       │
│       └── resources
│           └── tours.txt
│
├── README.md
└── pom.xml
```

## Funcionalidades

- Lectura de tours desde un archivo de texto.
- Búsqueda de tours por nombre.
- Búsqueda de tours por tipo.
- Búsqueda de tours por precio.
- Gestión de servicios turísticos mediante herencia.
- Aplicación de polimorfismo utilizando una colección `List<ServicioTuristico>`.
- Recorrido de la colección mediante un bucle `for-each`.

## Tecnologías Utilizadas

- Java 23
- Maven
- IntelliJ IDEA

## Instrucciones de Ejecución

1. Abrir el proyecto en IntelliJ IDEA.
2. Verificar que el archivo `tours.txt` se encuentre en `src/main/resources`.
3. Ejecutar la clase `Main.java`.
4. Los resultados se mostrarán en la consola.

## Autor

**Ignacio Andrés Navarrete Pérez**