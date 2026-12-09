
package edu.fiuba.algo3.modelo.tablero;

import edu.fiuba.algo3.modelo.terrenos.Suelo;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.ocupante.Ocupante;
import edu.fiuba.algo3.modelo.tablero.ocupante.ReceptorDeOcupante;
import edu.fiuba.algo3.modelo.tablero.ocupante.SinOcupante;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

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

    @Test
    public void test02SinOcupanteRecibirDanioNoModificaSuEstado() {
        // Arrange
        Ocupante sinOcupante = new SinOcupante();
        ReceptorDeOcupante receptor = mock(ReceptorDeOcupante.class);

        // Act
        sinOcupante.recibirDanio(5);
        sinOcupante.entregarseA(receptor);

        // Assert
        verify(receptor).recibirSinOcupante();
    }

    @Test
    public void test03SinOcupanteCaerEnAguaNoModificaSuEstado() {
        // Arrange
        Ocupante sinOcupante = new SinOcupante();
        ReceptorDeOcupante receptor = mock(ReceptorDeOcupante.class);

        // Act
        sinOcupante.caerEnAgua();
        sinOcupante.entregarseA(receptor);

        // Assert
        verify(receptor).recibirSinOcupante();
    }

    @Test
    public void test04SinOcupanteNoSeOfreceComoObjetivo() {
        // Arrange
        Ocupante sinOcupante = new SinOcupante();
        Casilla casilla = new Casilla(new Suelo(), new Posicion(0, 0));
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);

        // Act
        sinOcupante.ofrecerComoObjetivo(buscador, casilla);

        // Assert
        verifyNoInteractions(buscador);
    }
}