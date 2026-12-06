package edu.fiuba.algo3.modelo.partida.unidades.creadorDeMech;

import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Artilleria;

public class CreadorDeArtilleria implements CreadorDeMech {
    @Override
    public Mech crear() {
        return new Artilleria();
    }
}