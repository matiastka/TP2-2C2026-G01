package edu.fiuba.algo3.modelo.unidades.ataques;

import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.unidades.ataques.efectos.EfectoImpacto;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;

import java.util.ArrayList;
import java.util.List;

public class AtaqueArtilleria implements Ataque {
    private final int danio;
    private final int distancia;
    private final EfectoImpacto efectoAdyacente;

    public AtaqueArtilleria(int danio, int distancia, EfectoImpacto efectoAdyacente) {
        this.danio = danio;
        this.distancia = distancia;
        this.efectoAdyacente = efectoAdyacente;
    }

    @Override
    public List<Posicion> posicionesAmenazadasDesde(Posicion origen, Direccion direccion, Tablero tablero) {
        Posicion objetivo = objetivoDesde(origen, direccion);
        if (!tablero.estaEnRango(objetivo)) {
            return List.of();
        }
        List<Posicion> posiciones = new ArrayList<>();
        posiciones.add(objetivo);
        for (Direccion cardinal : Direccion.cardinales()) {
            Posicion adyacente = objetivo.siguienteEn(cardinal);
            if (tablero.estaEnRango(adyacente)) {
                posiciones.add(adyacente);
            }
        }
        return List.copyOf(posiciones);
    }

    @Override
    public void ofrecerObjetivoDesde(Posicion origen, Direccion direccion, Tablero tablero, BuscadorDeObjetivos buscador) {
        tablero.ofrecerComoObjetivoEn(objetivoDesde(origen, direccion), buscador);
    }

    @Override
    public void ejecutar(Posicion origen, Direccion direccion, Tablero tablero) {
        Posicion objetivo = objetivoDesde(origen, direccion);
        if (!tablero.estaEnRango(objetivo)) {
            return;
        }
        tablero.aplicarDanioEn(objetivo, this.danio);
        for (Direccion cardinal : Direccion.cardinales()) {
            tablero.aplicarEfectoDeImpactoEn(objetivo.siguienteEn(cardinal), this.efectoAdyacente, cardinal);
        }
    }

    private Posicion objetivoDesde(Posicion origen, Direccion direccion) {
        Posicion objetivo = origen;
        for (int i = 0; i < this.distancia; i++) {
            objetivo = objetivo.siguienteEn(direccion);
        }
        return objetivo;
    }
}
