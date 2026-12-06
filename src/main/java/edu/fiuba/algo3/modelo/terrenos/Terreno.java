package edu.fiuba.algo3.modelo.terrenos;

import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Transito;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeDestinos;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeEmergencias;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.ocupante.Ocupante;

public abstract class Terreno {
    public abstract String obtenerNombre();

    public void ofrecerParaEmergencia(BuscadorDeEmergencias buscador, Casilla casilla) {
        buscador.encontrarCasillaParaEmergencia(casilla);
    }

    public abstract void afectarA(Ocupante ocupante);

    public void abandonar(Ocupante ocupante) {
    }

    public void ofrecerComoObjetivo(BuscadorDeObjetivos buscador, Casilla casilla) {
    }

    public void recibirDanio(int danio, Casilla casilla) {
    }

    public void recibirTransito(Transito transito, Casilla casilla) {
        transito.atravesar(casilla);
    }

    public void ofrecerComoDestino(BuscadorDeDestinos buscador, Casilla casilla) {
        buscador.encontrarTerrenoSeguro(casilla);
    }

}
