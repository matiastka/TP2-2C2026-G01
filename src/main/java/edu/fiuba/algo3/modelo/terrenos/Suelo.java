package edu.fiuba.algo3.modelo.terrenos;

import edu.fiuba.algo3.modelo.tablero.ocupante.Ocupante;

public class Suelo extends Terreno {
    @Override
    public String obtenerNombre() {
        return "Suelo";
    }

    @Override
    public void afectarA(Ocupante ocupante){
    }
}
