
package edu.fiuba.algo3.entrega_4;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.partida.unidades.creadorDeVeks.FabricaDeVeks;
import edu.fiuba.algo3.modelo.partida.emergencia.GeneradorDeEmergencias;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class VekEmergidoTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";

    @Test
    public void test01UnVekEmergidoAnunciaSuAtaqueEnElTurnoSiguiente() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion posicionMech = new Posicion(6, 0);
        Mech mech = new Combate();
        mech.colocarseEn(posicionMech, tablero);
        GeneradorDeEmergencias generador = new GeneradorDeEmergencias(new FabricaDeVeks(), List.of(7));
        Partida partida = new Partida(tablero, List.of(mech), List.of(), generador);

        // Act
        partida.terminarFaseJugador();
        Vek vekEmergido = partida.obtenerVeks().get(0);

        // Assert
        assertTrue(vekEmergido.obtenerPosicionesAmenazadas(tablero).contains(posicionMech));
    }
}