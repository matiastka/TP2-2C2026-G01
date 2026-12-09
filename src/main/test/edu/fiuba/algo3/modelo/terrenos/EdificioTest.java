package edu.fiuba.algo3.modelo.terrenos;

import edu.fiuba.algo3.modelo.partida.emergencia.CasillasParaEmergencia;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.RedElectrica;
import edu.fiuba.algo3.modelo.tablero.Transito;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class EdificioTest {

    @Test
    public void test01EdificioBloqueaElTransito() {
        // Arrange
        Casilla casilla = new Casilla(new Edificio(new RedElectrica()), new Posicion(0, 0));
        Transito transito = mock(Transito.class);

        // Act
        casilla.recibirTransito(transito);

        // Assert
        verify(transito).chocarConTerreno(casilla);
    }

    @Test
    public void test02UnaCasillaConEdificioNoSeOfreceParaEmergencia() {
        // Arrange
        Casilla casilla = new Casilla(new Edificio(new RedElectrica()), new Posicion(0, 0));
        CasillasParaEmergencia candidatas = new CasillasParaEmergencia();

        // Act
        casilla.ofrecerParaEmergencia(candidatas);

        // Assert
        assertEquals(0, candidatas.primeras(1).size());
    }

    @Test
    public void test03RecibirDanioReduceLaRedElectrica() {
        // Arrange
        RedElectrica redElectrica = mock(RedElectrica.class);
        Edificio edificio = new Edificio(redElectrica);
        Casilla casilla = new Casilla(edificio, new Posicion(0, 0));

        // Act
        edificio.recibirDanio(1, casilla);

        // Assert
        verify(redElectrica).reducir();
    }

    @Test
    public void test04RecibirDanioConvierteElEdificioEnSuelo() {
        // Arrange
        Edificio edificio = new Edificio(new RedElectrica());
        Casilla casilla = new Casilla(edificio, new Posicion(0, 0));
        Transito transito = mock(Transito.class);
        edificio.recibirDanio(1, casilla);

        // Act
        casilla.recibirTransito(transito);

        // Assert
        verify(transito).atravesar(casilla);
    }

    @Test
    public void test05RecibirCeroDeDanioNoReduceLaRedElectrica() {
        // Arrange
        RedElectrica redElectrica = mock(RedElectrica.class);
        Edificio edificio = new Edificio(redElectrica);
        Casilla casilla = new Casilla(edificio, new Posicion(0, 0));

        // Act
        edificio.recibirDanio(0, casilla);

        // Assert
        verifyNoInteractions(redElectrica);
    }

    @Test
    public void test06EdificioSeOfreceComoObjetivo() {
        // Arrange
        Edificio edificio = new Edificio(new RedElectrica());
        Casilla casilla = new Casilla(edificio, new Posicion(0, 0));
        BuscadorDeObjetivos buscador = mock(BuscadorDeObjetivos.class);

        // Act
        edificio.ofrecerComoObjetivo(buscador, casilla);

        // Assert
        verify(buscador).encontrarEdificio(casilla);
    }
}