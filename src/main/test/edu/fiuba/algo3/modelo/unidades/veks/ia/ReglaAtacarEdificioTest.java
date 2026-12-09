
package edu.fiuba.algo3.modelo.unidades.veks.ia;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.ia.reglas.ReglaAtacarEdificio;
import edu.fiuba.algo3.modelo.unidades.veks.ia.reglas.ReglaPrioridadVek;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Saltador;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

public class ReglaAtacarEdificioTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";
    private static final String RUTA_MAPA_EDIFICIO = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_edificio.txt";

    @Test
    public void test01NoLeDelegaALaSiguienteReglaCuandoHayUnEdificioAlAlcance() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 1), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 2));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAtacarEdificio regla = new ReglaAtacarEdificio(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        verifyNoInteractions(siguiente);
    }

    @Test
    public void test02MueveAlVekALaPosicionDesdeDondeAtacaAlEdificio() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 1), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 2));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAtacarEdificio regla = new ReglaAtacarEdificio(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        assertEquals(new Posicion(3, 2), saltador.obtenerPosicion());
    }

    @Test
    public void test03PreparaElAtaqueContraElEdificioAlAlcance() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        int redInicial = tablero.obtenerRedElectrica();
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 1), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 2));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAtacarEdificio regla = new ReglaAtacarEdificio(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);
        saltador.resolverAtaque(tablero);

        // Assert
        assertEquals(redInicial - 1, tablero.obtenerRedElectrica());
    }

    @Test
    public void test04LeDelegaALaSiguienteReglaCuandoNoHayNingunEdificioAlAlcance() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 1), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 2));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAtacarEdificio regla = new ReglaAtacarEdificio(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        verify(siguiente).ejecutar(saltador, posicionesAlcanzables, tablero);
    }

    @Test
    public void test05LeDelegaALaSiguienteReglaSiSoloHayUnMechAlAlcance() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Mech mech = new Combate();
        mech.colocarseEn(new Posicion(3, 3), tablero);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 1), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 2));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAtacarEdificio regla = new ReglaAtacarEdificio(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        verify(siguiente).ejecutar(saltador, posicionesAlcanzables, tablero);
    }
}