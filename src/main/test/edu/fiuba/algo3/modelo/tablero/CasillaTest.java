package edu.fiuba.algo3.modelo.tablero;

import edu.fiuba.algo3.modelo.terrenos.Suelo;
import edu.fiuba.algo3.modelo.tablero.ocupante.Ocupante;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class CasillaTest {

    @Test
    public void test01UnaCasillaNuevaDejaAtravesarUnTransito() {
        // Arrange
        Casilla casilla = new Casilla(new Suelo(), new Posicion(0, 0));
        Transito transito = mock(Transito.class);

        // Act
        casilla.recibirTransito(transito);

        // Assert
        verify(transito).atravesar(casilla);
    }

    @Test
    public void test02UnaCasillaOcupadaHaceChocarAlTransitoConSuOcupante() {
        // Arrange
        Casilla casilla = new Casilla(new Suelo(), new Posicion(0, 0));
        casilla.ocupar(new Combate());
        Transito transito = mock(Transito.class);

        // Act
        casilla.recibirTransito(transito);

        // Assert
        verify(transito).chocarConOcupante(casilla);
    }

    @Test
    public void test03UnaCasillaDesocupadaVuelveADejarAtravesarUnTransito() {
        // Arrange
        Casilla casilla = new Casilla(new Suelo(), new Posicion(0, 0));
        casilla.ocupar(new Combate());
        casilla.desOcupar();
        Transito transito = mock(Transito.class);

        // Act
        casilla.recibirTransito(transito);

        // Assert
        verify(transito).atravesar(casilla);
    }

    @Test
    public void test04UnaCasillaLibreNoDevuelveNull() {
        // Arrange
        Casilla casilla = new Casilla(new Suelo(), new Posicion(0, 0));

        // Act
        Ocupante ocupante = casilla.obtenerOcupante();

        // Assert
        assertNotNull(ocupante);
    }
}
