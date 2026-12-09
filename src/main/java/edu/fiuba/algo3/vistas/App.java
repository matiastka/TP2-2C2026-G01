package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ControladorPartida;
import edu.fiuba.algo3.modelo.mapa.LectorDeMision;
import edu.fiuba.algo3.modelo.partida.Partida;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.concurrent.ThreadLocalRandom;

/**
 * JavaFX App
 */
public class App extends Application {
    private AudioJuego audioJuego;

    @Override
    public void start(Stage stage) {
        this.audioJuego = new AudioJuego();
        this.audioJuego.iniciarMusica();
        iniciarPartida(stage);
    }

    private void iniciarPartida(Stage stage) {
        int numeroMapa = ThreadLocalRandom.current().nextInt(1, 8);
        String rutaMapa = "src/main/java/edu/fiuba/algo3/modelo/mapa/mapa" + numeroMapa + ".txt";
        Partida partida = new LectorDeMision().leer(rutaMapa);
        VistaBarraEstado barraEstado = new VistaBarraEstado();
        ControladorPartida controlador = new ControladorPartida(partida, barraEstado);

        VistaPanelSuperior panelSuperior = new VistaPanelSuperior(partida);
        VistaPanelLateral panelLateral = new VistaPanelLateral(
                partida,
                barraEstado,
                controlador
        );
        VistaPrincipal vistaPrincipal = new VistaPrincipal(
                partida,
                panelSuperior,
                barraEstado,
                panelLateral,
                this.audioJuego,
                () -> iniciarPartida(stage)
        );

        Scene scene = new Scene(vistaPrincipal, 620, 690);
        stage.setTitle("Into the Breach");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        if (this.audioJuego != null) {
            this.audioJuego.detener();
        }
    }

    public static void main(String[] args) {
        launch();
    }

}