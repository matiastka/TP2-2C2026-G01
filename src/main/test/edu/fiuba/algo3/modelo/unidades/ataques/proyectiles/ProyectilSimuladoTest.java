package edu.fiuba.algo3.modelo.unidades.ataques.proyectiles;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Este;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

public class ProyectilSimuladoTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";
    private static final String RUTA_MAPA_MONTANA = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_montana.txt";
    private static final String RUTA_MAPA_EDIFICIO = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_edificio.txt";

    @Test
    public void test01LanzarDesdeOfreceComoObjetivoAlPrimerMechDeLaTrayectoria() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(2, 0);
        Posicion posObjetivo = new Posicion(2, 3);
        new Combate().colocarseEn(posObjetivo, tablero);
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);
        ProyectilSimulado proyectil = new ProyectilSimulado(new Este(), tablero, buscador);

        // Act
        proyectil.lanzarDesde(origen);

        // Assert
        verify(buscador).encontrarMech(tablero.enCasilla(posObjetivo));
    }

    @Test
    public void test02LanzarDesdeFrenaEnElPrimerOcupanteYNoOfreceAlMechDeAtras() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(2, 0);
        new Luciernaga().colocarseEn(new Posicion(2, 2), tablero);
        new Combate().colocarseEn(new Posicion(2, 5), tablero);
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);
        ProyectilSimulado proyectil = new ProyectilSimulado(new Este(), tablero, buscador);

        // Act
        proyectil.lanzarDesde(origen);

        // Assert
        verifyNoInteractions(buscador);
    }

    @Test
    public void test03LanzarDesdeFrenaEnUnaMontanaYNoOfreceAlMechDeAtras() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_MONTANA);
        Posicion origen = new Posicion(2, 0);
        new Combate().colocarseEn(new Posicion(2, 4), tablero);
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);
        ProyectilSimulado proyectil = new ProyectilSimulado(new Este(), tablero, buscador);

        // Act
        proyectil.lanzarDesde(origen);

        // Assert
        verifyNoInteractions(buscador);
    }

    @Test
    public void test04LanzarDesdeOfreceComoObjetivoAlEdificioDeLaTrayectoria() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_EDIFICIO);
        Posicion origen = new Posicion(3, 0);
        Posicion posEdificio = new Posicion(3, 3);
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);
        ProyectilSimulado proyectil = new ProyectilSimulado(new Este(), tablero, buscador);

        // Act
        proyectil.lanzarDesde(origen);

        // Assert
        verify(buscador).encontrarEdificio(tablero.enCasilla(posEdificio));
    }

    @Test
    public void test05LanzarDesdeNoOfreceNadaCuandoLaTrayectoriaEstaDespejada() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(2, 0);
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);
        ProyectilSimulado proyectil = new ProyectilSimulado(new Este(), tablero, buscador);

        // Act
        proyectil.lanzarDesde(origen);

        // Assert
        verifyNoInteractions(buscador);
    }
}
