package edu.fiuba.algo3.modelo.unidades.ataques;

import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.unidades.ataques.efectos.EfectoImpacto;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;
import edu.fiuba.algo3.modelo.unidades.ataques.proyectiles.ProyectilReal;
import edu.fiuba.algo3.modelo.unidades.ataques.proyectiles.ProyectilSimulado;
import edu.fiuba.algo3.modelo.unidades.ataques.proyectiles.ProyectilTrazador;

import java.util.List;

public class AtaqueLineaRecta implements Ataque {
    private final int danio;
    private final EfectoImpacto efecto;

    public AtaqueLineaRecta(int danio, EfectoImpacto efecto) {
        this.danio = danio;
        this.efecto = efecto;
    }

    @Override
    public List<Posicion> posicionesAmenazadasDesde(Posicion origen, Direccion direccion, Tablero tablero) {
        ProyectilTrazador proyectil = new ProyectilTrazador(direccion, tablero);
        proyectil.lanzarDesde(origen);
        return proyectil.obtenerRecorrido();
    }

    @Override
    public void ofrecerObjetivoDesde(Posicion origen, Direccion direccion, Tablero tablero, BuscadorDeObjetivos buscador) {
        new ProyectilSimulado(direccion, tablero, buscador).lanzarDesde(origen);
    }

    @Override
    public void ejecutar(Posicion origen, Direccion direccion, Tablero tablero) {
        new ProyectilReal(this.danio, this.efecto, direccion, tablero).lanzarDesde(origen);
    }
}
