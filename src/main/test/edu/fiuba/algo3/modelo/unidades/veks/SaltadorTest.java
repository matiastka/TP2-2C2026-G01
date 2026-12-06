
package edu.fiuba.algo3.modelo.unidades.veks;

import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.excepciones.DestinoNoAlcanzableException;
import edu.fiuba.algo3.modelo.mapa.ConstructorTablero;
import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Saltador;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SaltadorTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";

    @Test
    public void test01ElSaltadorAmenazaLaCasillaAdyacenteAlPrepararAtaque() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Saltador vek = new Saltador();
        vek.colocarseEn(new Posicion(3, 3), tablero);
        Posicion posObjetivo = new Posicion(3, 4);

        // Act
        vek.prepararAtaque(posObjetivo);

        // Assert
        assertEquals(List.of(posObjetivo), vek.obtenerPosicionesAmenazadas(tablero));
    }

    @Test
    public void test02ElSaltadorNoPuedeAtacarUnaCasillaNoAdyacente() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Saltador vek = new Saltador();
        vek.colocarseEn(new Posicion(3, 3), tablero);

        // Act & Assert
        assertThrows(DestinoNoAlcanzableException.class, () -> vek.prepararAtaque(new Posicion(3, 5)));
    }

    @Test
    public void test03ElSaltadorEmpiezaCon2DeVida() {
        // Arrange
        Saltador vek = new Saltador();

        // Act
        int vidaActual = vek.obtenerVida();

        // Assert
        assertEquals(2, vidaActual);
    }

    @Test
    public void test04ElSaltadorHace2DeDanioAlResolverSuAtaque() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Saltador vek = new Saltador();
        Mech mech = new Combate();
        Posicion posObjetivo = new Posicion(3, 4);
        vek.colocarseEn(new Posicion(3, 3), tablero);
        mech.colocarseEn(posObjetivo, tablero);
        vek.prepararAtaque(posObjetivo);

        // Act
        vek.resolverAtaque(tablero);

        // Assert
        assertEquals(1, mech.obtenerVida());
    }

    @Test
    public void test05ElSaltadorSeContaminaAlMoverseSobreAcido() {
        // Arrange
        Tablero tablero = new ConstructorTablero().construir(List.of("SC"));
        Saltador vek = new Saltador();
        vek.colocarseEn(new Posicion(0, 0), tablero);

        // Act
        vek.moverA(new Posicion(0, 1), tablero);

        // Assert
        assertEquals("Contaminado", vek.obtenerDescripcionSalud());
    }

    @Test
    public void test06ElSaltadorNoPuedeCruzarUnaMontana() {
        // Arrange
        Tablero tablero = new ConstructorTablero().construir(List.of("SMS"));
        Saltador vek = new Saltador();
        vek.colocarseEn(new Posicion(0, 0), tablero);

        // Act & Assert
        assertThrows(AccionInvalidaException.class, () -> vek.moverA(new Posicion(0, 2), tablero));
    }
}