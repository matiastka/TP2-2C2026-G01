package edu.fiuba.algo3.modelo.mapa;

import edu.fiuba.algo3.modelo.excepciones.TableroInvalidoException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContenidoDeMapaTest {

    @Test
    public void test01SinSeccionesTodoElContenidoEsTerreno() {
        // Arrange
        ContenidoDeMapa contenido = new ContenidoDeMapa(List.of("SS", "SS"));

        // Act
        List<String> terreno = contenido.terreno();

        // Assert
        assertEquals(List.of("SS", "SS"), terreno);
    }

    @Test
    public void test02ElTerrenoTerminaAntesDeLaSeccionDeMechs() {
        // Arrange
        ContenidoDeMapa contenido = new ContenidoDeMapa(
                List.of("SS", "SS", "MECHS", "Combate 0 0", "VEKS", "EMERGENCIAS", "Saltador"));

        // Act
        List<String> terreno = contenido.terreno();

        // Assert
        assertEquals(List.of("SS", "SS"), terreno);
    }

    @Test
    public void test03LosMechsSonLasLineasEntreMechsYVeks() {
        // Arrange
        ContenidoDeMapa contenido = new ContenidoDeMapa(
                List.of("SS", "MECHS", "Combate 0 0", "Canon 0 1", "VEKS", "Saltador 1 1", "EMERGENCIAS", "Saltador"));

        // Act
        List<String> mechs = contenido.mechs();

        // Assert
        assertEquals(List.of("Combate 0 0", "Canon 0 1"), mechs);
    }

    @Test
    public void test04ElOrdenDeEmergenciaSonLasLineasDespuesDeEmergencias() {
        // Arrange
        ContenidoDeMapa contenido = new ContenidoDeMapa(
                List.of("SS", "MECHS", "VEKS", "EMERGENCIAS", "Avispon", "Saltador"));

        // Act
        List<String> emergencias = contenido.emergencias();

        // Assert
        assertEquals(List.of("Avispon", "Saltador"), emergencias);
    }

    @Test
    public void test05SiFaltaLaSeccionDeVeksLanzaExcepcion() {
        // Arrange
        ContenidoDeMapa contenido = new ContenidoDeMapa(List.of("SS", "MECHS", "EMERGENCIAS", "Avispon"));

        // Act & Assert
        assertThrows(TableroInvalidoException.class, () -> contenido.veks());
    }
}
