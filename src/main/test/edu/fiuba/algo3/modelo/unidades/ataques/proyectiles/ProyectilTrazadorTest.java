package edu.fiuba.algo3.modelo.unidades.ataques.proyectiles;

import edu.fiuba.algo3.modelo.mapa.LectorDeMapa;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.direcciones.Este;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProyectilTrazadorTest {

    private static final String RUTA_MAPA_LIBRE = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_libre.txt";
    private static final String RUTA_MAPA_MONTANA = "src/main/test/edu/fiuba/algo3/modelo/mapa/mapa_montana.txt";

    @Test
    public void test01ElRecorridoLlegaHastaElPrimerOcupante() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        new Luciernaga().colocarseEn(new Posicion(2, 3), tablero);
        ProyectilTrazador proyectil = new ProyectilTrazador(new Este(), tablero);

        // Act
        proyectil.lanzarDesde(new Posicion(2, 0));

        // Assert
        assertEquals(List.of(new Posicion(2, 1), new Posicion(2, 2), new Posicion(2, 3)), proyectil.obtenerRecorrido());
    }

    @Test
    public void test02ElRecorridoFrenaEnUnaMontana() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_MONTANA);
        ProyectilTrazador proyectil = new ProyectilTrazador(new Este(), tablero);

        // Act
        proyectil.lanzarDesde(new Posicion(2, 0));

        // Assert
        assertEquals(List.of(new Posicion(2, 1), new Posicion(2, 2)), proyectil.obtenerRecorrido());
    }

    @Test
    public void test03ConLaLineaDespejadaElRecorridoLlegaAlBordeDelTablero() {
        // Arrange
        Tablero tablero = new LectorDeMapa().leer(RUTA_MAPA_LIBRE);
        ProyectilTrazador proyectil = new ProyectilTrazador(new Este(), tablero);

        // Act
        proyectil.lanzarDesde(new Posicion(2, 4));

        // Assert
        assertEquals(List.of(new Posicion(2, 5), new Posicion(2, 6), new Posicion(2, 7)), proyectil.obtenerRecorrido());
    }
}
