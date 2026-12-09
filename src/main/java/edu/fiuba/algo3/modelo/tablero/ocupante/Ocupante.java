package edu.fiuba.algo3.modelo.tablero.ocupante;

import edu.fiuba.algo3.modelo.Observador;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.Transito;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeEmergencias;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;
import edu.fiuba.algo3.modelo.tablero.emergencias.EmergenciaVek;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.ataques.efectos.EfectoImpacto;

import java.util.List;

public interface Ocupante {
    void agregarObservador(Observador observador);

    void quitarObservador(Observador observador);

    void recibirDanio(int danio);

    void caerEnAgua();

    void caerEnAcido();

    void serEmpujadoA(Posicion destino, Tablero tablero);

    void contaminarse();

    void salirDelAgua();

    void recibirTransito(Transito transito, Casilla casilla);

    void recibirEfectoDeImpacto(EfectoImpacto efecto, Posicion posicion, Direccion direccion, Tablero tablero);

    List<Vek> recibirEmergencia(EmergenciaVek emergencia, Casilla casilla, Tablero tablero);

    void ofrecerComoObjetivo(BuscadorDeObjetivos buscador, Casilla casilla);

    void ofrecerParaEmergencia(BuscadorDeEmergencias buscador, Casilla casilla);

    void entregarseA(ReceptorDeOcupante receptor);
}