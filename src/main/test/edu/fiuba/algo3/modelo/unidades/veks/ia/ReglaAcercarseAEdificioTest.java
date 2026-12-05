
package edu.fiuba.algo3.modelo.unidades.veks.ia;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.ia.reglas.ReglaAcercarseAEdificio;
import edu.fiuba.algo3.modelo.unidades.veks.ia.reglas.ReglaPrioridadVek;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Saltador;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

public class ReglaAcercarseAEdificioTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";
    private static final String RUTA_MAPA_EDIFICIO = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_edificio.txt";

    @Test
    public void test01NoLeDelegaALaSiguienteReglaCuandoHayUnEdificioYPosicionesAlcanzables() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 0), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 1), new Posicion(3, 2));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAcercarseAEdificio regla = new ReglaAcercarseAEdificio(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        verifyNoInteractions(siguiente);
    }

    @Test
    public void test02MueveAlVekALaPosicionMasCercanaAlEdificio() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 0), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 1), new Posicion(3, 2));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAcercarseAEdificio regla = new ReglaAcercarseAEdificio(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        assertEquals(new Posicion(3, 2), saltador.obtenerPosicion());
    }

    @Test
    public void test03NoAnunciaNingunAtaqueAlAcercarse() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        int redInicial = tablero.obtenerRedElectrica();
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 0), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 1), new Posicion(3, 2));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAcercarseAEdificio regla = new ReglaAcercarseAEdificio(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);
        saltador.resolverAtaque(tablero);

        // Assert
        assertEquals(redInicial, tablero.obtenerRedElectrica());
    }

    @Test
    public void test04LeDelegaALaSiguienteReglaCuandoNoHayEdificiosEnElTablero() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 0), tablero);
        List<Posicion> posicionesAlcanzables = List.of(new Posicion(3, 1), new Posicion(3, 2));
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAcercarseAEdificio regla = new ReglaAcercarseAEdificio(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        verify(siguiente).ejecutar(saltador, posicionesAlcanzables, tablero);
    }

    @Test
    public void test05LeDelegaALaSiguienteReglaCuandoNoHayPosicionesAlcanzables() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Vek saltador = new Saltador();
        saltador.colocarseEn(new Posicion(3, 0), tablero);
        List<Posicion> posicionesAlcanzables = List.of();
        ReglaPrioridadVek siguiente = mock(ReglaPrioridadVek.class);
        ReglaAcercarseAEdificio regla = new ReglaAcercarseAEdificio(siguiente);

        // Act
        regla.ejecutar(saltador, posicionesAlcanzables, tablero);

        // Assert
        verify(siguiente).ejecutar(saltador, posicionesAlcanzables, tablero);
    }
}