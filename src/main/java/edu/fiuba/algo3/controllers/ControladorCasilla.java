package edu.fiuba.algo3.controllers;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.vistas.AudioJuego;
import edu.fiuba.algo3.vistas.ReceptorDeClicEnCasilla;
import edu.fiuba.algo3.vistas.VistaBarraEstado;
import edu.fiuba.algo3.vistas.seleccion.ManejadorAccionesSeleccion;
import edu.fiuba.algo3.vistas.seleccion.SeleccionJugador;

public class ControladorCasilla implements ReceptorDeClicEnCasilla, ManejadorAccionesSeleccion {
    private final Partida partida;
    private final SeleccionJugador seleccion;
    private final VistaBarraEstado barraEstado;
    private final AudioJuego audioJuego;

    public ControladorCasilla(
            Partida partida,
            SeleccionJugador seleccion,
            VistaBarraEstado barraEstado,
            AudioJuego audioJuego
    ) {
        this.partida = partida;
        this.seleccion = seleccion;
        this.barraEstado = barraEstado;
        this.audioJuego = audioJuego;
    }

    @Override
    public void casillaSeleccionada(Casilla casilla) {
        try {
            this.seleccion.procesarClic(casilla, this);
        } catch (AccionInvalidaException excepcion) {
            this.barraEstado.mostrarError(excepcion.getMessage());
        }
    }

    @Override
    public void seleccionarMech(Mech mech) {
        this.seleccion.seleccionarMech(mech);
    }

    @Override
    public void mover(Mech mech, Posicion destino) {
        mech.moverA(destino, this.partida.obtenerTablero());
        this.seleccion.movimientoRealizado(mech);
    }

    @Override
    public void atacar(Mech mech, Posicion objetivo) {
        int veksEliminadosAntes = this.partida.obtenerVeksEliminados();
        mech.atacarA(objetivo, this.partida.obtenerTablero());
        this.audioJuego.reproducirAtaque(mech);
        this.partida.retirarVeksMuertos();
        if (this.partida.obtenerVeksEliminados() > veksEliminadosAntes) {
            this.audioJuego.reproducirMuerteVek();
        }
        this.seleccion.ataqueRealizado(mech);
        this.partida.verificarFinInmediato();
    }
}
