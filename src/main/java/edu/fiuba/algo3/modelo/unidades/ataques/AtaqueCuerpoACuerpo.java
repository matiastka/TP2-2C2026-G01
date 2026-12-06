package edu.fiuba.algo3.modelo.unidades.ataques;

import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.unidades.ataques.efectos.EfectoImpacto;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;

import java.util.List;

public class AtaqueCuerpoACuerpo implements Ataque {
    private final int danio;
    private final EfectoImpacto efecto;

    public AtaqueCuerpoACuerpo(int danio, EfectoImpacto efecto) {
        this.danio = danio;
        this.efecto = efecto;
    }

    @Override
    public List<Posicion> posicionesAmenazadasDesde(Posicion origen, Direccion direccion, Tablero tablero) {
        Posicion objetivo = origen.siguienteEn(direccion);
        if (!tablero.estaEnRango(objetivo)) {
            return List.of();
        }
        return List.of(objetivo);
    }

    @Override
    public void ofrecerObjetivoDesde(Posicion origen, Direccion direccion, Tablero tablero, BuscadorDeObjetivos buscador) {
        tablero.ofrecerComoObjetivoEn(origen.siguienteEn(direccion), buscador);
    }

    @Override
    public void ejecutar(Posicion origen, Direccion direccion, Tablero tablero) {
        Posicion objetivo = origen.siguienteEn(direccion);
        if (!tablero.estaEnRango(objetivo)) {
            return;
        }
        tablero.aplicarDanioEn(objetivo, this.danio);
        tablero.aplicarEfectoDeImpactoEn(objetivo, this.efecto, direccion);
    }
}
