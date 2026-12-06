package edu.fiuba.algo3.modelo.mapa;

import edu.fiuba.algo3.modelo.excepciones.TableroInvalidoException;

import java.util.List;

public class ContenidoDeMapa {

    private static final String MECHS = "MECHS";
    private static final String VEKS = "VEKS";
    private static final String EMERGENCIAS = "EMERGENCIAS";

    private final List<String> lineas;

    public ContenidoDeMapa(List<String> lineas) {
        this.lineas = List.copyOf(lineas);
    }

    public List<String> terreno() {
        if (!this.lineas.contains(MECHS)) {
            return this.lineas;
        }
        return this.lineas.subList(0, posicionDe(MECHS));
    }

    public List<String> mechs() {
        return this.lineas.subList(posicionDe(MECHS) + 1, posicionDe(VEKS));
    }

    public List<String> veks() {
        return this.lineas.subList(posicionDe(VEKS) + 1, posicionDe(EMERGENCIAS));
    }

    public List<String> emergencias() {
        return this.lineas.subList(posicionDe(EMERGENCIAS) + 1, this.lineas.size());
    }

    private int posicionDe(String titulo) {
        if (!this.lineas.contains(titulo)) {
            throw new TableroInvalidoException("Falta la seccion " + titulo + " en el mapa");
        }
        return this.lineas.indexOf(titulo);
    }
}
