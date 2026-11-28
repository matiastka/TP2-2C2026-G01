
package edu.fiuba.algo3.modelo.unidades.ataques;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Este;
import edu.fiuba.algo3.modelo.unidades.ataques.efectos.EfectoEmpujar;
import edu.fiuba.algo3.modelo.unidades.ataques.efectos.EfectoNulo;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

public class AtaqueLineaRectaTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";
    private static final String RUTA_MAPA_MONTANA = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_montana.txt";

    @Test
    public void test01EjecutarImpactaYDaniaAlPrimerOcupanteEnLineaRecta() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(2, 0);
        Vek objetivo = new Luciernaga();
        objetivo.colocarseEn(new Posicion(2, 3), tablero);
        Ataque ataque = new AtaqueLineaRecta(1, new EfectoNulo());

        // Act
        ataque.ejecutar(origen, new Este(), tablero);

        // Assert
        assertEquals(2, objetivo.obtenerVida());
    }

    @Test
    public void test02EjecutarFrenaEnElPrimerOcupanteYNoDaniaAlSegundo() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(2, 0);
        Vek primerObjetivo = new Luciernaga();
        Vek segundoObjetivo = new Luciernaga();
        primerObjetivo.colocarseEn(new Posicion(2, 2), tablero);
        segundoObjetivo.colocarseEn(new Posicion(2, 5), tablero);
        Ataque ataque = new AtaqueLineaRecta(1, new EfectoNulo());

        // Act
        ataque.ejecutar(origen, new Este(), tablero);

        // Assert
        assertEquals(3, segundoObjetivo.obtenerVida());
    }

    @Test
    public void test03EjecutarAplicaElEfectoDeImpactoAlOcupanteImpactado() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(2, 0);
        Vek objetivo = new Luciernaga();
        objetivo.colocarseEn(new Posicion(2, 3), tablero);
        Ataque ataque = new AtaqueLineaRecta(1, new EfectoEmpujar());

        // Act
        ataque.ejecutar(origen, new Este(), tablero);

        // Assert
        assertEquals(new Posicion(2, 4), objetivo.obtenerPosicion());
    }

    @Test
    public void test04EjecutarFrenaContraUnaMontanaYNoDaniaAlOcupanteDeAtras() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_MONTANA);
        Posicion origen = new Posicion(2, 0);
        Vek detrasDeMontana = new Luciernaga();
        detrasDeMontana.colocarseEn(new Posicion(2, 4), tablero);
        Ataque ataque = new AtaqueLineaRecta(1, new EfectoNulo());

        // Act
        ataque.ejecutar(origen, new Este(), tablero);

        // Assert
        assertEquals(3, detrasDeMontana.obtenerVida());
    }

    @Test
    public void test05OfrecerObjetivoDesdeOfreceAlPrimerMechDeLaLinea() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(2, 0);
        Posicion posObjetivo = new Posicion(2, 3);
        new Combate().colocarseEn(posObjetivo, tablero);
        Ataque ataque = new AtaqueLineaRecta(1, new EfectoNulo());
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);

        // Act
        ataque.ofrecerObjetivoDesde(origen, new Este(), tablero, buscador);

        // Assert
        verify(buscador).encontrarMech(tablero.enCasilla(posObjetivo));
    }

    @Test
    public void test06OfrecerObjetivoDesdeNoOfreceAlMechQueEstaDetrasDeUnaMontana() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_MONTANA);
        Posicion origen = new Posicion(2, 0);
        new Combate().colocarseEn(new Posicion(2, 4), tablero);
        Ataque ataque = new AtaqueLineaRecta(1, new EfectoNulo());
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);

        // Act
        ataque.ofrecerObjetivoDesde(origen, new Este(), tablero, buscador);

        // Assert
        verifyNoInteractions(buscador);
    }

    @Test
    public void test07OfrecerObjetivoDesdeNoOfreceNadaSiLaLineaEstaDespejada() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(2, 0);
        Ataque ataque = new AtaqueLineaRecta(1, new EfectoNulo());
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);

        // Act
        ataque.ofrecerObjetivoDesde(origen, new Este(), tablero, buscador);

        // Assert
        verifyNoInteractions(buscador);
    }

    @Test
    public void test08LasPosicionesAmenazadasLleganHastaElPrimerOcupante() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(2, 0);
        Vek objetivo = new Luciernaga();
        objetivo.colocarseEn(new Posicion(2, 3), tablero);
        Ataque ataque = new AtaqueLineaRecta(1, new EfectoNulo());

        // Act
        List<Posicion> amenazadas = ataque.posicionesAmenazadasDesde(origen, new Este(), tablero);

        // Assert
        assertEquals(List.of(new Posicion(2, 1), new Posicion(2, 2), new Posicion(2, 3)), amenazadas);
    }

    @Test
    public void test09LasPosicionesAmenazadasFrenanEnUnaMontana() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_MONTANA);
        Posicion origen = new Posicion(2, 0);
        Ataque ataque = new AtaqueLineaRecta(1, new EfectoNulo());

        // Act
        List<Posicion> amenazadas = ataque.posicionesAmenazadasDesde(origen, new Este(), tablero);

        // Assert
        assertEquals(List.of(new Posicion(2, 1), new Posicion(2, 2)), amenazadas);
    }
}
