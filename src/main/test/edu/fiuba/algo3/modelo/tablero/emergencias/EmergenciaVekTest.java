package edu.fiuba.algo3.modelo.tablero.emergencias;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class EmergenciaVekTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";

    @Test
    public void test01ResolverEnUnaCasillaLibreDevuelveAlVekQueEmergio() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion posicion = new Posicion(3, 3);
        Vek vek = new Luciernaga();
        EmergenciaVek emergencia = new EmergenciaVek(vek);

        // Act
        List<Vek> emergidos = emergencia.resolver(tablero.enCasilla(posicion), tablero);

        // Assert
        assertEquals(List.of(vek), emergidos);
    }

    @Test
    public void test02ResolverEnUnaCasillaOcupadaNoDevuelveNingunVek() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        Posicion posicion = new Posicion(3, 3);
        new Combate().colocarseEn(posicion, tablero);
        EmergenciaVek emergencia = new EmergenciaVek(new Luciernaga());

        // Act
        List<Vek> emergidos = emergencia.resolver(tablero.enCasilla(posicion), tablero);

        // Assert
        assertEquals(List.of(), emergidos);
    }

    @Test
    public void test03SeEntregaAlReceptorComoEmergenciaDeVek() {
        // Arrange
        Emergencia emergencia = new EmergenciaVek(new Luciernaga());
        ReceptorDeEmergencia receptor = mock(ReceptorDeEmergencia.class);

        // Act
        emergencia.entregarseA(receptor);

        // Assert
        verify(receptor).recibirEmergenciaVek();
    }
}
