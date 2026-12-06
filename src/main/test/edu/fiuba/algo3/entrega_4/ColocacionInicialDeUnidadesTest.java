package edu.fiuba.algo3.entrega_4;

import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Canon;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Avispon;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ColocacionInicialDeUnidadesTest {

    private static final String RUTA_MAPA_MONTANA = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_montana.txt";
    private static final String RUTA_MAPA_EDIFICIO = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_edificio.txt";
    private static final String RUTA_MAPA_AGUA = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_agua.txt";
    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";

    @Test
    public void test01UnMechNoPuedeColocarseSobreUnaMontana() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_MONTANA);
        Unidad mech = new Combate();

        // Act & Assert
        assertThrows(AccionInvalidaException.class, () -> mech.colocarseEn(new Posicion(2, 2), tablero));
    }

    @Test
    public void test02UnMechNoPuedeColocarseSobreUnEdificio() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Unidad mech = new Combate();

        // Act & Assert
        assertThrows(AccionInvalidaException.class, () -> mech.colocarseEn(new Posicion(3, 3), tablero));
    }

    @Test
    public void test03UnaUnidadNoPuedeColocarseSobreOtraUnidad() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        new Combate().colocarseEn(new Posicion(1, 1), tablero);
        Unidad otroMech = new Canon();

        // Act & Assert
        assertThrows(AccionInvalidaException.class, () -> otroMech.colocarseEn(new Posicion(1, 1), tablero));
    }

    @Test
    public void test04UnAvisponTampocoPuedeColocarseSobreUnaMontana() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_MONTANA);
        Unidad avispon = new Avispon();

        // Act & Assert
        assertThrows(AccionInvalidaException.class, () -> avispon.colocarseEn(new Posicion(2, 2), tablero));
    }

    @Test
    public void test05UnMechPuedeColocarseSobreAgua() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_AGUA);
        Unidad mech = new Combate();

        // Act & Assert
        assertDoesNotThrow(() -> mech.colocarseEn(new Posicion(2, 4), tablero));
    }
}
