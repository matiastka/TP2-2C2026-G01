package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ControladorPartida;
import edu.fiuba.algo3.modelo.mapa.LectorDeMision;
import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.vistas.componentes.BotonAccionTurno;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        String rutaMapa = "src/main/java/edu/fiuba/algo3/modelo/mapa/mapa1.txt";
        Partida partida = new LectorDeMision().leer(rutaMapa);

        VistaBarraEstado barraEstado = new VistaBarraEstado();
        BotonAccionTurno terminarTurno = new BotonAccionTurno("Terminar fase del jugador");
        ControladorPartida controlador = new ControladorPartida(partida, barraEstado);
        terminarTurno.setOnAction(controlador);

        VistaPanelSuperior panelSuperior = new VistaPanelSuperior(partida, terminarTurno);
        VistaPanelLateral panelLateral = new VistaPanelLateral(
                partida,
                barraEstado,
                controlador
        );
        VistaPrincipal vistaPrincipal = new VistaPrincipal(
                partida,
                panelSuperior,
                barraEstado,
                panelLateral
        );

        Scene scene = new Scene(vistaPrincipal, 620, 690);
        stage.setTitle("Into the Breach");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}