![tp2](https://github.com/matiastka/TP2-2C2026-G01/actions/workflows/build.yml/badge.svg)

# TP2 Algoritmos 3: Into the Breach

Trabajo Práctico número 2 de la materia Algoritmos y Programación III de FIUBA.

## Grupo 4

* **Integrante 1** - [Luz Martinez Acuña](https://github.com/lamparita97)
* **Integrante 2** - [Tomas Nicanor Correa](https://github.com/tomascorrea-commits)
* **Integrante 3** - [Lazaro Agustin Lopez](https://github.com/lazarolo641)
* **Integrante 4** - [Matías Tkaczyk](https://github.com/matiastka)

Correctores: **Joaquin Gomez y Mateo Castaño**

## Informe

El informe como pdf se encuentra en informe/TP2 2026 2C - Into the Breach.pdf

El enlace del informe se encuentra en el siguiente [link](https://docs.google.com/document/d/1LeVATs26KKa4fm8jjH1UVbMEz03Xvldr33mfRoJDq4I/edit?usp=sharing).

## Requisitos

- Java 11 ([OpenJDK](https://openjdk.java.net/install/) u [Oracle](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html))
- [Maven](https://maven.apache.org/)

JavaFX, JUnit 5 y Mockito se descargan automáticamente con Maven.

## Compilación y pruebas

Desde la carpeta del repositorio (donde está el `pom.xml`):

```bash
$ mvn clean test
```

Compila el proyecto y corre todas las pruebas.

## Ejecución

Desde la carpeta del repositorio:

```bash
$ mvn clean javafx:run
```

Alternativamente, se puede compilar y ejecutar desde IntelliJ IDEA: 
Abrir el proyecto como proyecto Maven y ejecutar la clase edu.fiuba.algo3.App, 
o el objetivo javafx:run desde el panel de Maven.

Compila y abre el juego.

## Mapa

Al iniciar una partida se elige al azar uno de los siete mapas (`mapa1.txt` a `mapa7.txt`), ubicados en `src/main/java/edu/fiuba/algo3/modelo/mapa/`. Cada archivo tiene cuatro partes:

1. Ocho filas de ocho letras con el terreno: `S` Suelo, `E` Edificio, `M` Montaña, `A` Agua, `C` Ácido.
2. `MECHS`: una línea por Mech con su tipo, fila y columna (por ejemplo `Combate 6 1`).
3. `VEKS`: una línea por Vek con su tipo, fila y columna (por ejemplo `Saltador 1 3`).
4. `EMERGENCIAS`: el orden de los tipos de Vek que van a emerger.

```
AMESSMSM
...
MECHS
Combate 6 1
VEKS
Saltador 1 3
EMERGENCIAS
Saltador
Avispon
Luciernaga
```

## Desarrollo

La [guía de desarrollo](./docs/Desarrollo.md) explica cómo configurar el ambiente.

## Licencia

Este repositorio se encuentra bajo la Licencia MIT.
