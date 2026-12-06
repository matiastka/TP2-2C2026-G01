package edu.fiuba.algo3.modelo.partida.unidades;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.GrupoDeUnidades;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;

public class Escuadron implements GrupoDeUnidades {

    private final List<Mech> mechs;

    public Escuadron(List<Mech> mechs) {
        this.mechs = new ArrayList<>(mechs);
    }

    public void reiniciarTurno() {
        for (Mech mech : this.mechs) {
            mech.reiniciarTurno();
        }
    }

    public void retirarDestruidos(Tablero tablero) {
        for (Mech mech : List.copyOf(this.mechs)) {
            mech.retirarseSiEstaDestruida(tablero, this);
        }
    }

    @Override
    public void retirar(Unidad unidad) {
        this.mechs.remove(unidad);
    }

    public boolean fueDestruido() {
        return this.mechs.isEmpty();
    }
}