
package edu.fiuba.algo3.modelo.terrenos;

import edu.fiuba.algo3.modelo.partida.emergencia.CasillasParaEmergencia;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.ocupante.Ocupante;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Transito;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class MontanaTest {

    @Test
    public void test01MontanaBloqueaElTransito() {
        // Arrange
        Casilla casilla = new Casilla(new Montana(), new Posicion(0, 0));
        Transito transito = mock(Transito.class);

        // Act
        casilla.recibirTransito(transito);

        // Assert
        verify(transito).chocarConTerreno(casilla);
    }

    @Test
    public void test02UnaCasillaDeMontanaNoSeOfreceParaEmergencia() {
        // Arrange
        Casilla casilla = new Casilla(new Montana(), new Posicion(0, 0));
        CasillasParaEmergencia candidatas = new CasillasParaEmergencia();

        // Act
        casilla.ofrecerParaEmergencia(candidatas);

        // Assert
        assertEquals(0, candidatas.primeras(1).size());
    }

    @Test
    public void test03MontanaNoAfectaAlOcupante() {
        // Arrange
        Montana montana = new Montana();
        Ocupante ocupante = mock(Ocupante.class);

        // Act
        montana.afectarA(ocupante);

        // Assert
        verifyNoInteractions(ocupante);
    }

    @Test
    public void test04MontanaNoSeOfreceComoObjetivo() {
        // Arrange
        Montana montana = new Montana();
        Casilla casilla = new Casilla(montana, new Posicion(0, 0));
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);

        // Act
        montana.ofrecerComoObjetivo(buscador, casilla);

        // Assert
        verifyNoInteractions(buscador);
    }
}