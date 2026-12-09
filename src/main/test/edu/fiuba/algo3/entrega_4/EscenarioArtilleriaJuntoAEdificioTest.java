
package edu.fiuba.algo3.entrega_4;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Artilleria;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class EscenarioArtilleriaJuntoAEdificioTest {

    private static final String RUTA_MAPA_EDIFICIO = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_edificio.txt";

    @Test
    public void test01ElVekDelCentroRecibeElDanioDeLaArtilleria() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Posicion posArtilleria = new Posicion(3, 5);
        Posicion posCentro = new Posicion(3, 1);
        Posicion posEmpujado = new Posicion(3, 2);
        Mech artilleria = new Artilleria();
        Vek vekCentro = new Luciernaga();
        Vek vekEmpujado = new Luciernaga();
        artilleria.colocarseEn(posArtilleria, tablero);
        vekCentro.colocarseEn(posCentro, tablero);
        vekEmpujado.colocarseEn(posEmpujado, tablero);

        // Act
        artilleria.atacarA(posCentro, tablero);

        // Assert
        assertEquals(2, vekCentro.obtenerVida());
    }

    @Test
    public void test02ElVekEmpujadoContraElEdificioRecibeDanioPorElChoque() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Posicion posArtilleria = new Posicion(3, 5);
        Posicion posCentro = new Posicion(3, 1);
        Posicion posEmpujado = new Posicion(3, 2);
        Mech artilleria = new Artilleria();
        Vek vekCentro = new Luciernaga();
        Vek vekEmpujado = new Luciernaga();
        artilleria.colocarseEn(posArtilleria, tablero);
        vekCentro.colocarseEn(posCentro, tablero);
        vekEmpujado.colocarseEn(posEmpujado, tablero);

        // Act
        artilleria.atacarA(posCentro, tablero);

        // Assert
        assertEquals(2, vekEmpujado.obtenerVida());
    }

    @Test
    public void test03ElChoqueContraElEdificioReduceLaRedElectrica() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        int redInicial = tablero.obtenerRedElectrica();
        Posicion posArtilleria = new Posicion(3, 5);
        Posicion posCentro = new Posicion(3, 1);
        Posicion posEmpujado = new Posicion(3, 2);
        Mech artilleria = new Artilleria();
        Vek vekCentro = new Luciernaga();
        Vek vekEmpujado = new Luciernaga();
        artilleria.colocarseEn(posArtilleria, tablero);
        vekCentro.colocarseEn(posCentro, tablero);
        vekEmpujado.colocarseEn(posEmpujado, tablero);

        // Act
        artilleria.atacarA(posCentro, tablero);

        // Assert
        assertEquals(redInicial - 1, tablero.obtenerRedElectrica());
    }

    @Test
    public void test04ElVekEmpujadoContraElEdificioNoCambiaDeCasilla() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Posicion posArtilleria = new Posicion(3, 5);
        Posicion posCentro = new Posicion(3, 1);
        Posicion posEmpujado = new Posicion(3, 2);
        Mech artilleria = new Artilleria();
        Vek vekCentro = new Luciernaga();
        Vek vekEmpujado = new Luciernaga();
        artilleria.colocarseEn(posArtilleria, tablero);
        vekCentro.colocarseEn(posCentro, tablero);
        vekEmpujado.colocarseEn(posEmpujado, tablero);

        // Act
        artilleria.atacarA(posCentro, tablero);

        // Assert
        assertSame(vekEmpujado, tablero.enCasilla(posEmpujado).obtenerOcupante());
    }
}