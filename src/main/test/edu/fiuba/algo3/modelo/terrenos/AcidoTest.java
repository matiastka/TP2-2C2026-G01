
package edu.fiuba.algo3.modelo.terrenos;

import edu.fiuba.algo3.modelo.partida.emergencia.CasillasParaEmergencia;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeDestinos;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Transito;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Avispon;
import edu.fiuba.algo3.modelo.unidades.veks.unidadesVek.Luciernaga;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AcidoTest {

    @Test
    public void test01RecibirTransitoDejaAtravesar() {
        // Arrange
        Casilla casilla = new Casilla(new Acido(), new Posicion(0, 0));
        Transito transito = mock(Transito.class);

        // Act
        casilla.recibirTransito(transito);

        // Assert
        verify(transito).atravesar(casilla);
    }

    @Test
    public void test02UnaLuciernagaQueCaeEnAcidoQuedaContaminada() {
        // Arrange
        Acido acido = new Acido();
        Luciernaga luciernaga = new Luciernaga();

        // Act
        acido.afectarA(luciernaga);

        // Assert
        assertEquals("Contaminado", luciernaga.obtenerDescripcionSalud());
    }

    @Test
    public void test03UnAvisponSobreAcidoNoSeContamina() {
        // Arrange
        Acido acido = new Acido();
        Avispon avispon = new Avispon();

        // Act
        acido.afectarA(avispon);

        // Assert
        assertEquals("Sano", avispon.obtenerDescripcionSalud());
    }

    @Test
    public void test04ElAcidoNoSeOfreceComoDestinoSeguro() {
        // Arrange
        Acido acido = new Acido();
        Casilla casilla = new Casilla(acido, new Posicion(0, 0));
        BuscadorDeDestinos buscador = mock(BuscadorDeDestinos.class);

        // Act
        acido.ofrecerComoDestino(buscador, casilla);

        // Assert
        verifyNoInteractions(buscador);
    }

    @Test
    public void test05UnaCasillaDeAcidoLibreSeOfreceParaEmergencia() {
        // Arrange
        Casilla casilla = new Casilla(new Acido(), new Posicion(0, 0));
        CasillasParaEmergencia candidatas = new CasillasParaEmergencia();

        // Act
        casilla.ofrecerParaEmergencia(candidatas);

        // Assert
        assertEquals(1, candidatas.primeras(1).size());
    }
}