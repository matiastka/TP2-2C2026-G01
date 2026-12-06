package edu.fiuba.algo3.modelo.unidades;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

public class RetiroDeUnidadTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";

    @Test
    public void test01UnaUnidadDestruidaLeAvisaASuGrupoQueSeRetira() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Unidad unidad = new Combate();
        unidad.colocarseEn(new Posicion(3, 3), tablero);
        unidad.recibirDanio(3);
        GrupoDeUnidades grupo = mock(GrupoDeUnidades.class);

        // Act
        unidad.retirarseSiEstaDestruida(tablero, grupo);

        // Assert
        verify(grupo).retirar(unidad);
    }

    @Test
    public void test02UnaUnidadConVidaNoLeAvisaNadaASuGrupo() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Unidad unidad = new Combate();
        unidad.colocarseEn(new Posicion(3, 3), tablero);
        unidad.recibirDanio(1);
        GrupoDeUnidades grupo = mock(GrupoDeUnidades.class);

        // Act
        unidad.retirarseSiEstaDestruida(tablero, grupo);

        // Assert
        verifyNoInteractions(grupo);
    }
}
