package edu.fiuba.algo3.modelo.mapa;

import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.excepciones.TableroInvalidoException;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Canon;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LectorDeMisionTest {

    private static final String RUTA_MISION_SIMPLE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mision_simple.txt";
    private static final String RUTA_MISION_DESCONOCIDA = "src/main/test/edu/fiuba/algo3/modelo/mapa/mision_unidad_desconocida.txt";

    @Test
    public void test01ElMechDelMapaOcupaSuCasillaInicial() {
        // Arrange
        LectorDeMision lector = new LectorDeMision();

        // Act
        Partida partida = lector.leer(RUTA_MISION_SIMPLE);

        // Assert
        assertThrows(AccionInvalidaException.class, () -> new Canon().colocarseEn(new Posicion(7, 7), partida.obtenerTablero()));
    }

    @Test
    public void test02ElVekDelMapaEntraALaPartida() {
        // Arrange
        LectorDeMision lector = new LectorDeMision();

        // Act
        Partida partida = lector.leer(RUTA_MISION_SIMPLE);

        // Assert
        assertEquals("Luciernaga", partida.obtenerVeks().get(0).obtenerNombre());
    }

    @Test
    public void test03ElPrimerVekQueEmergeEsElPrimeroDelOrdenDelMapa() {
        // Arrange
        Partida partida = new LectorDeMision().leer(RUTA_MISION_SIMPLE);

        // Act
        List<Vek> emergidos = partida.obtenerTablero().resolverEmergencias();

        // Assert
        assertEquals("Avispon", emergidos.get(0).obtenerNombre());
    }

    @Test
    public void test04UnaUnidadDesconocidaEnElMapaLanzaExcepcion() {
        // Arrange
        LectorDeMision lector = new LectorDeMision();

        // Act & Assert
        assertThrows(TableroInvalidoException.class, () -> lector.leer(RUTA_MISION_DESCONOCIDA));
    }
}
