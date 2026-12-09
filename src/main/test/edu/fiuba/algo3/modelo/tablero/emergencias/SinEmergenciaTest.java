
package edu.fiuba.algo3.modelo.tablero.emergencias;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class SinEmergenciaTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";

    @Test
    public void test01ResolverSobreCasillaLibreLaDejaLibre() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Casilla casilla = tablero.enCasilla(new Posicion(3, 3));
        Emergencia sinEmergencia = new SinEmergencia();

        // Act
        sinEmergencia.resolver(casilla, tablero);
        Combate otraUnidad = new Combate();
        otraUnidad.colocarseEn(new Posicion(3, 3), tablero);

        // Assert
        assertEquals(new Posicion(3, 3), otraUnidad.obtenerPosicion());
    }

    @Test
    public void test02ResolverSobreCasillaOcupadaNoDaniaAlOcupante() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion posicion = new Posicion(3, 3);
        Mech mech = new Combate();
        mech.colocarseEn(posicion, tablero);
        Casilla casilla = tablero.enCasilla(posicion);
        Emergencia sinEmergencia = new SinEmergencia();

        // Act
        sinEmergencia.resolver(casilla, tablero);

        // Assert
        assertEquals(3, mech.obtenerVida());
    }

    @Test
    public void test03SeEntregaAlReceptorComoSinEmergencia() {
        // Arrange
        Emergencia sinEmergencia = new SinEmergencia();
        ReceptorDeEmergencia receptor = mock(ReceptorDeEmergencia.class);

        // Act
        sinEmergencia.entregarseA(receptor);

        // Assert
        verify(receptor).recibirSinEmergencia();
    }
}
