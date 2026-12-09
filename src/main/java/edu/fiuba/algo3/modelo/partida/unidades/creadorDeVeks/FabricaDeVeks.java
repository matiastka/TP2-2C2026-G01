package edu.fiuba.algo3.modelo.partida.unidades.creadorDeVeks;

import edu.fiuba.algo3.modelo.unidades.veks.Vek;

import java.util.List;

public class FabricaDeVeks {

    private final List<CreadorDeVek> creadores;
    private int siguiente;

    public FabricaDeVeks() {
        this(List.of(new CreadorDeSaltador(), new CreadorDeAvispon(), new CreadorDeLuciernaga()));
    }

    public FabricaDeVeks(List<CreadorDeVek> creadores) {
        this.creadores = List.copyOf(creadores);
        this.siguiente = 0;
    }

    public Vek crearSiguiente() {
        Vek vek = this.creadores.get(this.siguiente).crear();
        this.siguiente = (this.siguiente + 1) % this.creadores.size();
        return vek;
    }
}