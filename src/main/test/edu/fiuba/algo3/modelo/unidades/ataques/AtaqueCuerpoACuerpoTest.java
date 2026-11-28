
package edu.fiuba.algo3.modelo.unidades.ataques;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Este;
import edu.fiuba.algo3.modelo.tablero.direcciones.Norte;
import edu.fiuba.algo3.modelo.unidades.ataques.efectos.EfectoEmpujar;
import edu.fiuba.algo3.modelo.unidades.ataques.efectos.EfectoNulo;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

public class AtaqueCuerpoACuerpoTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";

    @Test
    public void test01EjecutarDaniaAlOcupanteEnLaCasillaAdyacente() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(3, 3);
        Vek objetivo = new Luciernaga();
        objetivo.colocarseEn(new Posicion(3, 4), tablero);
        Ataque ataque = new AtaqueCuerpoACuerpo(2, new EfectoNulo());

        // Act
        ataque.ejecutar(origen, new Este(), tablero);

        // Assert
        assertEquals(1, objetivo.obtenerVida());
    }

    @Test
    public void test02EjecutarAplicaElEfectoDeImpactoAlOcupante() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(3, 3);
        Vek objetivo = new Luciernaga();
        objetivo.colocarseEn(new Posicion(3, 4), tablero);
        Ataque ataque = new AtaqueCuerpoACuerpo(1, new EfectoEmpujar());

        // Act
        ataque.ejecutar(origen, new Este(), tablero);

        // Assert
        assertEquals(new Posicion(3, 5), objetivo.obtenerPosicion());
    }

    @Test
    public void test03EjecutarNoDaniaAUnOcupanteQueNoEstaAdyacente() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(3, 3);
        Vek noAdyacente = new Luciernaga();
        noAdyacente.colocarseEn(new Posicion(3, 5), tablero);
        Ataque ataque = new AtaqueCuerpoACuerpo(2, new EfectoNulo());

        // Act
        ataque.ejecutar(origen, new Este(), tablero);

        // Assert
        assertEquals(3, noAdyacente.obtenerVida());
    }

    @Test
    public void test04EjecutarHaciaFueraDelTableroNoLanzaExcepcion() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(0, 0);
        Ataque ataque = new AtaqueCuerpoACuerpo(2, new EfectoNulo());

        // Act & Assert
        assertDoesNotThrow(() -> ataque.ejecutar(origen, new Norte(), tablero));
    }

    @Test
    public void test05OfrecerObjetivoDesdeOfreceAlMechDeLaCasillaAdyacente() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(3, 3);
        Posicion adyacente = new Posicion(3, 4);
        new Combate().colocarseEn(adyacente, tablero);
        Ataque ataque = new AtaqueCuerpoACuerpo(2, new EfectoNulo());
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);

        // Act
        ataque.ofrecerObjetivoDesde(origen, new Este(), tablero, buscador);

        // Assert
        verify(buscador).encontrarMech(tablero.enCasilla(adyacente));
    }

    @Test
    public void test06OfrecerObjetivoDesdeNoOfreceNadaCuandoApuntaFueraDelTablero() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(0, 0);
        Ataque ataque = new AtaqueCuerpoACuerpo(2, new EfectoNulo());
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);

        // Act
        ataque.ofrecerObjetivoDesde(origen, new Norte(), tablero, buscador);

        // Assert
        verifyNoInteractions(buscador);
    }
}
