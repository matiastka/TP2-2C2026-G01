package edu.fiuba.algo3.modelo.tablero;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class SinOcupanteTest {

    @Test
    public void test01SinOcupanteDejaQueElTerrenoRecibaElTransito() {
        // Arrange
        Ocupante sinOcupante = new SinOcupante();
        Casilla casilla = mock(Casilla.class);
        Transito transito = mock(Transito.class);

        // Act
        sinOcupante.recibirTransito(transito, casilla);

        // Assert
        verify(casilla).recibirTransitoEnTerreno(transito);
    }
}
