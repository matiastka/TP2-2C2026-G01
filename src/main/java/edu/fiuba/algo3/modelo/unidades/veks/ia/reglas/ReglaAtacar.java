package edu.fiuba.algo3.modelo.unidades.veks.ia.reglas;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.ia.ataque.AtaquePosible;

import java.util.ArrayList;
import java.util.List;

public abstract class ReglaAtacar implements ReglaPrioridadVek {

    private final ReglaPrioridadVek siguiente;

    protected ReglaAtacar(ReglaPrioridadVek siguiente) {
        this.siguiente = siguiente;
    }

    @Override
    public void ejecutar(Vek vek, List<Posicion> posicionesAlcanzables, Tablero tablero) {
        List<AtaquePosible> ataquesPosibles = new ArrayList<>();
        for (Posicion destino : posicionesAlcanzables) {
            for (Direccion direccion : Direccion.cardinales()) {
                AtaquePosible ataque = crearAtaque(destino, direccion, ataquesPosibles);
                vek.ofrecerObjetivoDesde(destino, direccion, tablero, ataque);
            }
        }
        if (ataquesPosibles.isEmpty()) {
            this.siguiente.ejecutar(vek, posicionesAlcanzables, tablero);
            return;
        }
        ataquesPosibles.get(0).ejecutarCon(vek, tablero);
    }

    protected abstract AtaquePosible crearAtaque(Posicion destino, Direccion direccion, List<AtaquePosible> ataquesPosibles);
}
