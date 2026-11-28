package edu.fiuba.algo3.modelo.unidades.ataques.proyectiles;

import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;

import java.util.ArrayList;
import java.util.List;

public class ProyectilTrazador extends Proyectil {

    private final List<Posicion> recorrido = new ArrayList<>();

    public ProyectilTrazador(Direccion direccion, Tablero tablero) {
        super(direccion, tablero);
    }

    @Override
    public void atravesar(Casilla casilla) {
        this.recorrido.add(casilla.obtenerPosicion());
        super.atravesar(casilla);
    }

    @Override
    protected void impactar(Casilla casilla) {
        this.recorrido.add(casilla.obtenerPosicion());
    }

    public List<Posicion> obtenerRecorrido() {
        return List.copyOf(this.recorrido);
    }
}
