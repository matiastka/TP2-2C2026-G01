
package edu.fiuba.algo3.modelo.unidades.mechs;

import edu.fiuba.algo3.modelo.excepciones.ArmaSumergidaException;
import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mechs.estado.arma.EstadoArma;
import edu.fiuba.algo3.modelo.unidades.mechs.estado.arma.EstadoArmaOperativa;
import edu.fiuba.algo3.modelo.unidades.mechs.estado.arma.EstadoArmaSumergida;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Canon;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EstadoArmaTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";

    @Test
    public void test01UnArmaOperativaDaniaAlObjetivo() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Mech canonMech = new Canon();
        Vek objetivo = new Luciernaga();
        Posicion posObjetivo = new Posicion(2, 3);
        canonMech.colocarseEn(new Posicion(2, 0), tablero);
        objetivo.colocarseEn(posObjetivo, tablero);
        EstadoArma estadoArma = new EstadoArmaOperativa();

        // Act
        estadoArma.usar(canonMech, posObjetivo, tablero);

        // Assert
        assertEquals(2, objetivo.obtenerVida());
    }

    @Test
    public void test02UnArmaSumergidaNoPuedeUsarse() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Mech canonMech = new Canon();
        canonMech.colocarseEn(new Posicion(2, 0), tablero);
        EstadoArma estadoArma = new EstadoArmaSumergida();

        // Act & Assert
        assertThrows(ArmaSumergidaException.class, () -> estadoArma.usar(canonMech, new Posicion(2, 3), tablero));
    }
}