package edu.fiuba.algo3.modelo.tablero.buscadores;

import edu.fiuba.algo3.modelo.tablero.Casilla;

public interface BuscadorDeObjetivos {
    void encontrarMech(Casilla casilla);

    void encontrarEdificio(Casilla casilla);
}
