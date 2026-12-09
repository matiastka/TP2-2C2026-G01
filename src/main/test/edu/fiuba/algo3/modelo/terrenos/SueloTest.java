package edu.fiuba.algo3.modelo.terrenos;

import edu.fiuba.algo3.modelo.partida.emergencia.CasillasParaEmergencia;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeDestinos;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Transito;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class SueloTest {

    @Test
    public void test01RecibirTransitoDejaAtravesar() {
        // Arrange
        Casilla casilla = new Casilla(new Suelo(), new Posicion(0, 0));
        Transito transito = mock(Transito.class);

        // Act
        casilla.recibirTransito(transito);

        // Assert
        verify(transito).atravesar(casilla);
    }

    @Test
    public void test02SueloNoLeHaceNadaAUnaLuciernaga() {
        // Arrange
        Luciernaga luciernaga = new Luciernaga();
        Suelo suelo = new Suelo();
        int vidaEsperada = 3;

        // Act
        suelo.afectarA(luciernaga);

        // Assert
        assertEquals(vidaEsperada, luciernaga.obtenerVida());
    }

    @Test
    public void test03UnaCasillaDeSueloLibreSeOfreceParaUnaEmergencia() {
        // Arrange
        Casilla casilla = new Casilla(new Suelo(), new Posicion(0, 0));
        CasillasParaEmergencia candidatas = new CasillasParaEmergencia();

        // Act
        casilla.ofrecerParaEmergencia(candidatas);

        // Assert
        assertEquals(1, candidatas.primeras(1).size());
    }

    @Test
    public void test04SueloSeOfreceComoDestinoSeguro() {
        // Arrange
        Suelo suelo = new Suelo();
        Casilla casilla = new Casilla(suelo, new Posicion(0, 0));
        BuscadorDeDestinos buscador = mock(BuscadorDeDestinos.class);

        // Act
        suelo.ofrecerComoDestino(buscador, casilla);

        // Assert
        verify(buscador).encontrarTerrenoSeguro(casilla);
    }
}