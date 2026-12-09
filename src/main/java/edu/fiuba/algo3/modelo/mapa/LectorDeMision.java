package edu.fiuba.algo3.modelo.mapa;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import edu.fiuba.algo3.modelo.excepciones.TableroInvalidoException;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.partida.emergencia.GeneradorDeEmergencias;
import edu.fiuba.algo3.modelo.partida.unidades.Enjambre;
import edu.fiuba.algo3.modelo.partida.unidades.Escuadron;
import edu.fiuba.algo3.modelo.partida.unidades.creadorDeMech.CreadorDeArtilleria;
import edu.fiuba.algo3.modelo.partida.unidades.creadorDeMech.CreadorDeCanon;
import edu.fiuba.algo3.modelo.partida.unidades.creadorDeMech.CreadorDeCombate;
import edu.fiuba.algo3.modelo.partida.unidades.creadorDeMech.CreadorDeMech;
import edu.fiuba.algo3.modelo.partida.unidades.creadorDeVeks.CreadorDeAvispon;
import edu.fiuba.algo3.modelo.partida.unidades.creadorDeVeks.CreadorDeLuciernaga;
import edu.fiuba.algo3.modelo.partida.unidades.creadorDeVeks.CreadorDeSaltador;
import edu.fiuba.algo3.modelo.partida.unidades.creadorDeVeks.CreadorDeVek;
import edu.fiuba.algo3.modelo.partida.unidades.creadorDeVeks.FabricaDeVeks;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.veks.ia.InteligenciaArtificialVek;

public class LectorDeMision {

    private static final Map<String, CreadorDeMech> CREADORES_DE_MECH = Map.of(
            "Combate", new CreadorDeCombate(),
            "Canon", new CreadorDeCanon(),
            "Artilleria", new CreadorDeArtilleria()
    );
    private static final Map<String, CreadorDeVek> CREADORES_DE_VEK = Map.of(
            "Saltador", new CreadorDeSaltador(),
            "Luciernaga", new CreadorDeLuciernaga(),
            "Avispon", new CreadorDeAvispon()
    );

    public Partida leer(String ruta) {
        ContenidoDeMapa contenido = new LectorDeMapa().leerContenido(ruta);
        Tablero tablero = new ConstructorTablero().construir(contenido.terreno());
        List<Mech> mechs = colocarMechs(contenido.mechs(), tablero);
        List<Vek> veks = colocarVeks(contenido.veks(), tablero);
        FabricaDeVeks fabrica = new FabricaDeVeks(ordenDeEmergencia(contenido.emergencias()));
        return new Partida(
                tablero,
                new Escuadron(mechs),
                new Enjambre(veks, new InteligenciaArtificialVek()),
                new GeneradorDeEmergencias(fabrica)
        );
    }

    private List<Mech> colocarMechs(List<String> lineas, Tablero tablero) {
        List<Mech> mechs = new ArrayList<>();
        for (String linea : lineas) {
            String[] datos = separar(linea);
            Mech mech = buscar(CREADORES_DE_MECH, datos[0]).crear();
            colocar(mech, datos, tablero);
            mechs.add(mech);
        }
        return mechs;
    }

    private List<Vek> colocarVeks(List<String> lineas, Tablero tablero) {
        List<Vek> veks = new ArrayList<>();
        for (String linea : lineas) {
            String[] datos = separar(linea);
            Vek vek = buscar(CREADORES_DE_VEK, datos[0]).crear();
            colocar(vek, datos, tablero);
            veks.add(vek);
        }
        return veks;
    }

    private List<CreadorDeVek> ordenDeEmergencia(List<String> lineas) {
        if (lineas.isEmpty()) {
            throw new TableroInvalidoException("El mapa no tiene orden de emergencia");
        }
        List<CreadorDeVek> orden = new ArrayList<>();
        for (String nombre : lineas) {
            orden.add(buscar(CREADORES_DE_VEK, nombre));
        }
        return orden;
    }

    private String[] separar(String linea) {
        String[] datos = linea.split("\\s+");
        if (datos.length != 3) {
            throw new TableroInvalidoException("Linea de unidad invalida: " + linea);
        }
        return datos;
    }

    private void colocar(Unidad unidad, String[] datos, Tablero tablero) {
        try {
            int fila = Integer.parseInt(datos[1]);
            int columna = Integer.parseInt(datos[2]);
            unidad.colocarseEn(new Posicion(fila, columna), tablero);
        } catch (NumberFormatException e) {
            throw new TableroInvalidoException("Posicion invalida: " + datos[1] + " " + datos[2]);
        }
    }

    private <T> T buscar(Map<String, T> creadores, String nombre) {
        if (!creadores.containsKey(nombre)) {
            throw new TableroInvalidoException("Unidad desconocida: " + nombre);
        }
        return creadores.get(nombre);
    }
}
