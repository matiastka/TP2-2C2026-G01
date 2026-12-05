package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;

public class CreadorDeCombate implements CreadorDeMech {

    @Override
    public Mech crear() {
        return new Combate();
    }
}
