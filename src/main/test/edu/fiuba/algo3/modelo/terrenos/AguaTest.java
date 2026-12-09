
package edu.fiuba.algo3.modelo.terrenos;

import edu.fiuba.algo3.modelo.partida.emergencia.CasillasParaEmergencia;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeDestinos;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.ocupante.Ocupante;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Transito;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AguaTest {

    @Test
    public void test01RecibirTransitoDejaAtravesar() {
        // Arrange
        Casilla casilla = new Casilla(new Agua(), new Posicion(0, 0));
        Transito transito = mock(Transito.class);

        // Act
        casilla.recibirTransito(transito);

        // Assert
        verify(transito).atravesar(casilla);
    }

    @Test
    public void test02UnaLuciernagaQueCaeAlAguaMuere() {
        // Arrange
        Luciernaga luciernaga = new Luciernaga();
        Agua agua = new Agua();
        int vidaEsperada = 0;

        // Act
        agua.afectarA(luciernaga);

        // Assert
        assertEquals(vidaEsperada, luciernaga.obtenerVida());
    }

    @Test
    public void test03UnMechCombateQueCaeAlAguaNoPierdeVida() {
        // Arrange
        Combate combate = new Combate();
        Agua agua = new Agua();
        int vidaEsperada = 3;

        // Act
        agua.afectarA(combate);

        // Assert
        assertEquals(vidaEsperada, combate.obtenerVida());
    }

    @Test
    public void test04UnaCasillaDeAguaNoSeOfreceParaUnaEmergencia() {
        // Arrange
        Casilla casilla = new Casilla(new Agua(), new Posicion(0, 0));
        CasillasParaEmergencia candidatas = new CasillasParaEmergencia();

        // Act
        casilla.ofrecerParaEmergencia(candidatas);

        // Assert
        assertEquals(0, candidatas.primeras(1).size());
    }

    @Test
    public void test05ElAguaNoSeOfreceComoDestinoSeguro() {
        // Arrange
        Agua agua = new Agua();
        Casilla casilla = new Casilla(agua, new Posicion(0, 0));
        BuscadorDeDestinos buscador = mock(BuscadorDeDestinos.class);

        // Act
        agua.ofrecerComoDestino(buscador, casilla);

        // Assert
        verifyNoInteractions(buscador);
    }

    @Test
    public void test06AbandonarElAguaLeAvisaAlOcupante() {
        // Arrange
        Agua agua = new Agua();
        Ocupante ocupante = mock(Ocupante.class);

        // Act
        agua.abandonar(ocupante);

        // Assert
        verify(ocupante).salirDelAgua();
    }
}