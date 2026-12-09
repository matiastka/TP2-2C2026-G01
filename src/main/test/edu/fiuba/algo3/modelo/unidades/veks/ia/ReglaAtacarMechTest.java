
package edu.fiuba.algo3.modelo.unidades.veks.ia;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.ia.reglas.ReglaAtacarMech;
import edu.fiuba.algo3.modelo.unidades.veks.ia.reglas.ReglaPrioridadVek;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Saltador;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

public class ReglaAtacarMechTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";
    private static final String RUTA_MAPA_EDIFICIO = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_edificio.txt";

    @Test
    public void test01NoLeDelegaALaSiguienteReglaCuandoHayUnMechAlAlcance() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Mech mech = new Combate();
        mech.colocarseEn(new Posicion(3, 5), tablero);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 3), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 3), new Posicion(3, 4));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAtacarMech regla = new ReglaAtacarMech(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        verifyNoInteractions(siguiente);
    }

    @Test
    public void test02MueveAlVekALaPosicionDesdeDondeAtacaAlMech() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Mech mech = new Combate();
        mech.colocarseEn(new Posicion(3, 5), tablero);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 3), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 4));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAtacarMech regla = new ReglaAtacarMech(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        assertEquals(new Posicion(3, 4), saltador.obtenerPosicion());
    }

    @Test
    public void test03PreparaElAtaqueContraElMechAlAlcance() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Mech mech = new Combate();
        mech.colocarseEn(new Posicion(3, 5), tablero);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 3), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 4));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAtacarMech regla = new ReglaAtacarMech(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);
        saltador.resolverAtaque(tablero);

        // Assert
        assertEquals(1, mech.obtenerVida());
    }

    @Test
    public void test04LeDelegaALaSiguienteReglaCuandoNoHayNingunMechAlAlcance() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 3), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 3), new Posicion(3, 4));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAtacarMech regla = new ReglaAtacarMech(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        verify(siguiente).ejecutar(saltador, posicionesAlcanzables, tablero);
    }

    @Test
    public void test05LeDelegaALaSiguienteReglaSiSoloHayUnEdificioAlAlcance() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 1), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 2));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAtacarMech regla = new ReglaAtacarMech(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        verify(siguiente).ejecutar(saltador, posicionesAlcanzables, tablero);
    }
}