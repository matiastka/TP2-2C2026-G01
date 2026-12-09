package edu.fiuba.algo3.modelo.unidades.ataques.efectos;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;
import edu.fiuba.algo3.modelo.tablero.ocupante.Ocupante;

public interface EfectoImpacto {
    void aplicar(Ocupante ocupante, Posicion posicionImpacto, Direccion direccion, Tablero tablero);
}
