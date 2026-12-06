package edu.fiuba.algo3.modelo.partida.unidades.creadorDeMech;

import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Canon;

public class CreadorDeCanon implements CreadorDeMech {
    @Override
    public Mech crear() {
        return new Canon();
    }
}