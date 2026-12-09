package edu.fiuba.algo3.modelo.unidades;

import edu.fiuba.algo3.modelo.SujetoObservable;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeEmergencias;
import edu.fiuba.algo3.modelo.tablero.buscadores.BuscadorDeObjetivos;
import edu.fiuba.algo3.modelo.tablero.direcciones.Direccion;
import edu.fiuba.algo3.modelo.tablero.emergencias.EmergenciaVek;
import edu.fiuba.algo3.modelo.tablero.ocupante.Ocupante;
import edu.fiuba.algo3.modelo.unidades.estados.EstadoContaminado;
import edu.fiuba.algo3.modelo.unidades.estados.EstadoSalud;
import edu.fiuba.algo3.modelo.unidades.estados.EstadoSano;
import edu.fiuba.algo3.modelo.unidades.movimientos.Movimiento;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import edu.fiuba.algo3.modelo.unidades.ataques.efectos.EfectoImpacto;

import java.util.List;

public abstract class Unidad extends SujetoObservable implements Ocupante {
    private int vida;
    private int rango;
    private Posicion posicion;
    private EstadoSalud estadoSalud;
    private Movimiento movimiento;

    protected Unidad(int vida, int rango, Movimiento movimiento) {
        this.vida = vida;
        this.rango = rango;
        this.estadoSalud = new EstadoSano();
        this.movimiento = movimiento;
    }

    protected void ejecutarMovimiento(Posicion destino, Tablero tablero) {
        this.movimiento.validarCamino(this.posicion, destino, this.obtenerRango(), tablero);
        reubicarEn(destino, tablero);
    }

    protected void reubicarEn(Posicion destino, Tablero tablero) {
        tablero.abandonarCasilla(this.posicion, this);
        trasladarA(destino, tablero);
        tablero.aplicarEfectoDeTerrenoEn(destino,this);
    }

    protected void reubicarSinEfectoEn(Posicion destino, Tablero tablero) {
        trasladarA(destino, tablero);
    }

    private void trasladarA(Posicion destino, Tablero tablero) {
        tablero.trasladar(this, this.posicion, destino);
        this.posicion = destino;
    }

    public void colocarseEn(Posicion posicion, Tablero tablero) {
        this.movimiento.validarDestino(posicion, tablero);
        tablero.ocuparCasilla(posicion, this);
        this.posicion = posicion;
    }

    public int obtenerRango() {
        return rango;
    }

    @Override
    public void recibirDanio(int danio) {
        this.vida -= this.estadoSalud.calcularDanio(danio);
        notificarObservadores();
    }

    public int obtenerVida() {
        return vida;
    }

    public abstract String obtenerNombre();

    public Posicion obtenerPosicion() {
        return posicion;
    }

    @Override
    public void contaminarse(){
        this.estadoSalud = new EstadoContaminado();
        notificarObservadores();
    }

    public void agregarSiPuedeTerminarEn(Posicion destino, List<Posicion> destinos, Tablero tablero) {
        if (this.posicion.equals(destino)) {
            destinos.add(destino);
            return;
        }
        try {
            this.movimiento.validarCamino(this.posicion, destino, this.rango, tablero);
        } catch (AccionInvalidaException e) {
            return;
        }
        tablero.ofrecerDestinoAMovimiento(destino, this.movimiento, destinos);
    }

    public abstract void hundirse();

    @Override
    public void caerEnAgua(){
        movimiento.caerEnAgua(this);
    }

    @Override
    public void caerEnAcido(){
        movimiento.caerEnAcido(this);
    }

    @Override
    public void serEmpujadoA(Posicion destino, Tablero tablero) {
        if (this.obtenerVida() > 0) {
            reubicarEn(destino, tablero);
        }
    }

    public abstract void moverA(Posicion destino, Tablero tablero);

    protected EstadoSalud obtenerEstadoSalud() {
        return this.estadoSalud;
    }

    public String obtenerDescripcionSalud() {
        return this.estadoSalud.obtenerDescripcion();
    }

    protected void establecerEstadoSalud(EstadoSalud estado) {
        this.estadoSalud = estado;
        notificarObservadores();
    }

    @Override
    public void recibirTransito(Transito transito, Casilla casilla) {
        transito.chocarConOcupante(casilla);
    }

    @Override
    public void recibirEfectoDeImpacto(EfectoImpacto efecto, Posicion posicion, Direccion direccion, Tablero tablero) {
        efecto.aplicar(this, posicion, direccion, tablero);
    }

    @Override
    public void ofrecerComoObjetivo(BuscadorDeObjetivos buscador, Casilla casilla) {
    }

    @Override
    public List<Vek> recibirEmergencia(EmergenciaVek emergencia, Casilla casilla, Tablero tablero) {
        emergencia.serBloqueadaPor(this);
        return List.of();
    }

    public void agregarSiPuedeLlegarA(Posicion destino, List<Posicion> destinos, Tablero tablero) {
        try {
            this.movimiento.validarCamino(this.posicion, destino, this.rango, tablero);
        } catch (AccionInvalidaException e) {
            return;
        }
        destinos.add(destino);
    }

    @Override
    public void ofrecerParaEmergencia(BuscadorDeEmergencias buscador, Casilla casilla) {
    }

    public void retirarseSiEstaDestruida(Tablero tablero, GrupoDeUnidades grupo) {
        if (this.vida > 0) {
            return;
        }
        tablero.desOcuparCasilla(this.posicion);
        grupo.retirar(this);
    }


}