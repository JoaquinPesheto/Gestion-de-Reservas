# Sistema de Reservas de Hotel

Proyecto desarrollado en Java para la materia **Programación Orientada a Objetos**.

## Descripción

El sistema permite gestionar reservas de hotel utilizando conceptos fundamentales de Programación Orientada a Objetos (POO), colecciones y Streams de Java.

Las reservas pueden ser de tipo simple o premium. Las reservas premium incluyen servicios adicionales que modifican el importe final de la reserva.

## Tecnologías utilizadas

* Java
* Programación Orientada a Objetos (POO)
* Interfaces
* Clases Abstractas
* Herencia
* Polimorfismo
* HashMap
* Java Streams
* Lectura de archivos TXT

## Estructura del proyecto

```text
src
│
├── model
│   ├── Reserva.java
│   ├── ReservaSimple.java
│   └── ReservaPremium.java
│
├── service
│   ├── Service.java
│   └── Lectura.java
│
├── serviceImpl
│   ├── ServiceImpl.java
│   └── LecturaImpl.java
│
└── main
    └── Main.java
```

## Conceptos aplicados

### Abstracción

La clase `Reserva` es abstracta y define el comportamiento común de todas las reservas.

### Herencia

Las clases `ReservaSimple` y `ReservaPremium` heredan de `Reserva`.

### Polimorfismo

Cada tipo de reserva implementa su propia versión del método:

```java
calcularImporteFinal()
```

### Interfaces

Se utilizan las interfaces:

```java
Service
Lectura
```

para desacoplar la lógica de negocio de sus implementaciones.

### Colecciones

Se utiliza:

```java
HashMap<Integer, Reserva>
```

para almacenar y acceder rápidamente a las reservas mediante su código.

### Streams

Se utilizan Streams para realizar operaciones como:

* Filtrado
* Ordenamiento
* Búsquedas
* Promedios
* Conteos
* Obtención de máximos

## Funcionalidades

* Mostrar todas las reservas.
* Buscar una reserva por código.
* Calcular la recaudación total.
* Obtener la reserva con mayor importe final.
* Contar reservas premium.
* Mostrar reservas con importe superior a $100.000.
* Calcular el promedio de importes finales.
* Mostrar clientes con reservas premium.
* Ordenar reservas de mayor a menor importe.


## Autor

Proyecto realizado por Joaquin Kerz como práctica y evaluación de Programación Orientada a Objetos.
