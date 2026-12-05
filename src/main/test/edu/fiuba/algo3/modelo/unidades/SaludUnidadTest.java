package edu.fiuba.algo3.modelo.unidades;

import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SaludUnidadTest {

    @Test
    public void test01UnaUnidadNuevaEstaSana() {
        // Arrange
        Unidad unidad = new Combate();

        // Act
        String descripcion = unidad.obtenerDescripcionSalud();

        // Assert
        assertEquals("Sano", descripcion);
    }

    @Test
    public void test02UnaUnidadQueSeContaminaQuedaContaminada() {
        // Arrange
        Unidad unidad = new Combate();

        // Act
        unidad.contaminarse();

        // Assert
        assertEquals("Contaminado", unidad.obtenerDescripcionSalud());
    }
}
