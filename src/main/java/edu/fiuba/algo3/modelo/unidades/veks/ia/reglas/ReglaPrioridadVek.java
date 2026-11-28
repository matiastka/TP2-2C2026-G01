package edu.fiuba.algo3.modelo.unidades.veks.ia.reglas;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;

import java.util.List;

public interface ReglaPrioridadVek {
    boolean intentarEjecutar(Vek vek, List<Posicion> posicionesAlcanzables, Tablero tablero);
}