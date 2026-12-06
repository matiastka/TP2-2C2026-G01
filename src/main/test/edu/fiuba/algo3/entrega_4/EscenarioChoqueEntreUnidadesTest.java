
package edu.fiuba.algo3.entrega_4;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class EscenarioChoqueEntreUnidadesTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";

    @Test
    public void test01LaUnidadContraLaQueChocaTambienRecibeDanio() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(3, 2);
        Posicion objetivo = new Posicion(3, 3);
        Posicion bloqueo = new Posicion(3, 4);
        Mech mech = new Combate();
        Unidad objetivoVek = new Luciernaga();
        Unidad bloqueador = new Luciernaga();
        mech.colocarseEn(origen, tablero);
        objetivoVek.colocarseEn(objetivo, tablero);
        bloqueador.colocarseEn(bloqueo, tablero);

        // Act
        mech.atacarA(objetivo, tablero);

        // Assert
        assertEquals(2, bloqueador.obtenerVida());
    }

    @Test
    public void test02LaUnidadContraLaQueChocaNoCambiaDeCasilla() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion origen = new Posicion(3, 2);
        Posicion objetivo = new Posicion(3, 3);
        Posicion bloqueo = new Posicion(3, 4);
        Mech mech = new Combate();
        Unidad objetivoVek = new Luciernaga();
        Unidad bloqueador = new Luciernaga();
        mech.colocarseEn(origen, tablero);
        objetivoVek.colocarseEn(objetivo, tablero);
        bloqueador.colocarseEn(bloqueo, tablero);

        // Act
        mech.atacarA(objetivo, tablero);

        // Assert
        assertSame(bloqueador, tablero.enCasilla(bloqueo).obtenerOcupante());
    }
}