package edu.fiuba.algo3.modelo.terrenos;

import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeDestinos;
import edu.fiuba.algo3.modelo.tablero.ocupante.Ocupante;

public class Acido extends Terreno {
    @Override
    public String obtenerNombre() {
        return "Acido";
    }

    @Override
    public void afectarA(Ocupante ocupante) {
        ocupante.caerEnAcido();
    }

    @Override
    public void ofrecerComoDestino(BuscadorDeDestinos buscador, Casilla casilla) {
    }

}