# Llanquihue Tour App

## Descripción

Aplicación desarrollada en Java para gestionar los servicios turísticos de la agencia **Llanquihue Tour**.

Durante el desarrollo del proyecto se implementaron los principales conceptos de Programación Orientada a Objetos (POO), incluyendo:

- Encapsulamiento.
- Composición.
- Herencia.
- Polimorfismo.
- Interfaces.
- Uso de `instanceof`.
- Colecciones (`ArrayList` y `List`).
- Interfaz gráfica utilizando `JOptionPane`.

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

- Carga de tours desde un archivo de texto.
- Búsqueda de tours por nombre.
- Búsqueda de tours por tipo.
- Búsqueda de tours por precio.
- Gestión de servicios turísticos mediante herencia.
- Aplicación de polimorfismo utilizando una colección `List<ServicioTuristico>`.
- Implementación de la interfaz `Registrable`.
- Uso de `instanceof` para identificar tipos de objetos.
- Registro de entidades mediante una interfaz gráfica con `JOptionPane`.
- Visualización de los registros creados desde la interfaz gráfica.

## Tecnologías Utilizadas

- Java 23
- Maven
- IntelliJ IDEA

## Instrucciones de Ejecución

1. Abrir el proyecto en IntelliJ IDEA.
2. Ejecutar la clase `Main.java`.
3. Utilizar el menú gráfico para:
    - Registrar un guía.
    - Registrar una ruta gastronómica.
    - Visualizar los registros almacenados.
4. Salir de la aplicación cuando finalice.

## Autor

**Ignacio Andrés Navarrete Pérez**