package edu.fiuba.algo3.modelo.partida.emergencia;

import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeEmergencias;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;

import java.util.ArrayList;
import java.util.List;

public class CasillasParaEmergencia implements BuscadorDeEmergencias {

    private final List<Posicion> posiciones = new ArrayList<>();

    @Override
    public void encontrarCasillaParaEmergencia(Casilla casilla) {
        this.posiciones.add(casilla.obtenerPosicion());
    }

    public List<Posicion> primeras(int cantidad) {
        List<Posicion> primeras = new ArrayList<>();
        for (Posicion posicion : this.posiciones) {
            if (primeras.size() < cantidad) {
                primeras.add(posicion);
            }
        }
        return primeras;
    }
}