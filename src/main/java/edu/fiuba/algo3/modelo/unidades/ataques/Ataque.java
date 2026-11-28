package edu.fiuba.algo3.modelo.unidades.ataques;

import java.util.List;

import edu.fiuba.algo3.modelo.tablero.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;

public interface Ataque {

    void ejecutar(Posicion origen, Direccion direccion, Tablero tablero);

    void ofrecerObjetivoDesde(Posicion origen, Direccion direccion, Tablero tablero, BuscadorDeObjetivos buscador);
    
    List<Posicion> posicionesAmenazadasDesde(Posicion origen, Direccion direccion, Tablero tablero);
}
