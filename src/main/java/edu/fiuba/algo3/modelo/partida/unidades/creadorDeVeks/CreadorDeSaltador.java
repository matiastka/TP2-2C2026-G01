package edu.fiuba.algo3.modelo.partida.unidades.creadorDeVeks;

import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Saltador;

public class CreadorDeSaltador implements CreadorDeVek {
    @Override
    public Vek crear() {
        return new Saltador();
    }
}