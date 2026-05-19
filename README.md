# Guild Quest Studios

## Descripción del proyecto

Este proyecto es una implementación en Java de un sistema tipo RPG que utiliza los patrones de diseño Factory Method y Abstract Factory para la creación de personajes y equipamiento.

El sistema permite crear distintos tipos de personajes y asignarles equipamiento basado en diferentes temáticas.



## Patrones de diseño utilizados

### Factory Method

Se utiliza para la creación de personajes sin especificar la clase concreta.

- Guerrero
- Mago
- Arquero

Cada tipo de personaje es creado mediante su respectiva fábrica.

### Abstract Factory

Se utiliza para la creación de familias de objetos relacionados (armas y armaduras).

- Vikingo
- Élfico
- Demoníaco

Cada fábrica genera un conjunto coherente de equipamiento.


## Estructura del sistema

### Personajes

- Personaje (interfaz)
- Guerrero
- Mago
- Arquero

### Equipamiento

- Arma (interfaz)
- Armadura (interfaz)
- HachaVikinga
- ArcoElfico
- EspadaDemoniaca
- CueroMetal
- TunicaHojas
- EscamasDragon

### Fábricas

- FabricaPersonajes
- FabricaGuerrero
- FabricaMago
- FabricaArquero
- FabricaEquipamiento
- FabricaVikingo
- FabricaElfica
- FabricaDemonica

### Sistema

- EquipadorPersonaje
- MenuJugador
- JuegoDemo


## Ejecución del proyecto

1. Abrir el proyecto en NetBeans
2. Ejecutar la clase JuegoDemo
3. Seguir las instrucciones del menú


## Objetivo

Aplicar patrones de diseño creacionales para mejorar la organización, escalabilidad y mantenimiento del código en un sistema de videojuego.


