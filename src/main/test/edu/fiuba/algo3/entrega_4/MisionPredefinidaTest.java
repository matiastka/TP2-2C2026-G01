
package edu.fiuba.algo3.entrega_4;

import edu.fiuba.algo3.modelo.mapa.LectorDeMision;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.partida.estado.ReceptorDeEstadoPartida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.ocupante.ReceptorDeOcupante;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class MisionPredefinidaTest {

    private static final String RUTA_MAPA_1 = "src/main/java/edu/fiuba/algo3/modelo/mapa/mapa1.txt";

    @Test
    public void test01LaMisionPredefinidaEmpiezaEnElTurno1() {
        // Arrange
        Partida partida = new LectorDeMision().leer(RUTA_MAPA_1);

        // Act
        int turno = partida.obtenerNumeroDeTurno();

        // Assert
        assertEquals(1, turno);
    }

    @Test
    public void test02LaMisionPredefinidaEmpiezaEnJuego() {
        // Arrange
        Partida partida = new LectorDeMision().leer(RUTA_MAPA_1);
        ReceptorDeEstadoPartida receptor = mock(ReceptorDeEstadoPartida.class);

        // Act
        partida.informarEstadoA(receptor);

        // Assert
        verify(receptor).partidaEnJuego();
    }

    @Test
    public void test03LaMisionPredefinidaTieneLosTresMechsDelMapa() {
        // Arrange
        Partida partida = new LectorDeMision().leer(RUTA_MAPA_1);
        Tablero tablero = partida.obtenerTablero();
        ReceptorDeOcupante receptor = mock(ReceptorDeOcupante.class);

        // Act
        tablero.enCasilla(new Posicion(6, 1)).obtenerOcupante().entregarseA(receptor);
        tablero.enCasilla(new Posicion(6, 2)).obtenerOcupante().entregarseA(receptor);
        tablero.enCasilla(new Posicion(6, 3)).obtenerOcupante().entregarseA(receptor);

        // Assert
        verify(receptor, times(3)).recibirMech(any(Mech.class));
    }

    @Test
    public void test04ElPrimerVekQueEmergeEsElPrimeroDelOrdenDelMapa() {
        // Arrange
        Partida partida = new LectorDeMision().leer(RUTA_MAPA_1);

        // Act
        partida.terminarFaseJugador();
        List<Vek> veks = partida.obtenerVeks();
        Vek primerVekEmergido = veks.get(veks.size() - 1);

        // Assert
        assertEquals("Saltador", primerVekEmergido.obtenerNombre());
    }
}