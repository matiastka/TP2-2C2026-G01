package edu.fiuba.algo3.modelo.unidades.veks.ia.reglas;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;
import edu.fiuba.algo3.modelo.unidades.veks.ia.ataque.AtaqueAEdificio;
import edu.fiuba.algo3.modelo.unidades.veks.ia.ataque.AtaquePosible;

import java.util.List;

public class ReglaAtacarEdificio extends ReglaAtacar {

    public ReglaAtacarEdificio(ReglaPrioridadVek siguiente) {
        super(siguiente);
    }

    @Override
    protected AtaquePosible crearAtaque(Posicion destino, Direccion direccion, List<AtaquePosible> ataquesPosibles) {
        return new AtaqueAEdificio(destino, direccion, ataquesPosibles);
    }
}