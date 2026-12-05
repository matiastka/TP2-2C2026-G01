![tp2](https://github.com/matiastka/TP2-2C2026-G01/actions/workflows/build.yml/badge.svg)

# TP2 Algoritmos 3: Into the Breach

Trabajo Práctico número 2 de la materia Algoritmos y Programación III de FIUBA.

## Grupo 4

* **Integrante 1** - [Luz Martinez Acuña](https://github.com/lamparita97)
* **Integrante 2** - [Tomas Nicanor Correa](https://github.com/tomascorrea-commits)
* **Integrante 3** - [Lazaro Agustin Lopez](https://github.com/lazarolo641)
* **Integrante 4** - [Matías Tkaczyk](https://github.com/matiastka)

Correctores: **Joaquin Gomez y Mateo Castaño**

## Aplicacion
La versión más reciente de la aplicación puede encontrarse en la pestaña [releases](https://github.com/fiuba/algo3_proyecto_base_tp2/releases/latest) y ejecutarse en Linux, Windows o Mac de esta forma:

```bash
$ java -jar <archivo.jar>
```

## Informe

El informe como pdf se encuentra en ...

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

Compila y abre el juego.

## Mapa

La misión se carga desde `src/main/java/edu/fiuba/algo3/modelo/mapa/mapa1.txt`. El archivo tiene cuatro partes:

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
