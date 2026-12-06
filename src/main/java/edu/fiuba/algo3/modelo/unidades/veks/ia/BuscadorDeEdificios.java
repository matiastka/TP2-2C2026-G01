package edu.fiuba.algo3.modelo.unidades.veks.ia;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;

public class BuscadorDeEdificios implements BuscadorDeObjetivos {

    private final List<Posicion> edificios = new ArrayList<>();

    @Override
    public void encontrarMech(Casilla casilla) {
    }

    @Override
    public void encontrarEdificio(Casilla casilla) {
        this.edificios.add(casilla.obtenerPosicion());
    }

    public List<Posicion> obtenerEdificios() {
        return this.edificios;
    }
}
