package edu.fiuba.algo3.modelo.unidades.ataques.proyectiles;

import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;

public class ProyectilSimulado extends Proyectil {

    private final BuscadorDeObjetivos buscador;

    public ProyectilSimulado(Direccion direccion, Tablero tablero, BuscadorDeObjetivos buscador) {
        super(direccion, tablero);
        this.buscador = buscador;
    }

    @Override
    protected void impactar(Casilla casilla) {
        casilla.ofrecerComoObjetivo(this.buscador);
    }
}
