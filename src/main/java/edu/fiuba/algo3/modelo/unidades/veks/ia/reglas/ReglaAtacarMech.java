package edu.fiuba.algo3.modelo.unidades.veks.ia.reglas;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;
import edu.fiuba.algo3.modelo.unidades.veks.ia.ataque.AtaqueAMech;
import edu.fiuba.algo3.modelo.unidades.veks.ia.ataque.AtaquePosible;

import java.util.List;

public class ReglaAtacarMech extends ReglaAtacar {

    public ReglaAtacarMech(ReglaPrioridadVek siguiente) {
        super(siguiente);
    }

    @Override
    public AtaquePosible crearAtaque(Posicion destino, Direccion direccion, List<AtaquePosible> ataquesPosibles) {
        return new AtaqueAMech(destino, direccion, ataquesPosibles);
    }
}
