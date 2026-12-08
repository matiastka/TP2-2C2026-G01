package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.Partida;
import edu.fiuba.algo3.vistas.componentes.IndicadorRedElectrica;
import edu.fiuba.algo3.vistas.componentes.IndicadorTurno;
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;

public class VistaPanelSuperior extends HBox {
    public VistaPanelSuperior(Partida partida) {
        IndicadorTurno indicadorTurno = new IndicadorTurno(partida);
        IndicadorRedElectrica indicadorRedElectrica = new IndicadorRedElectrica(partida);
        setPadding(new Insets(10));
        setSpacing(12);
        setStyle("-fx-background-color: #37474f;");
        getChildren().addAll(indicadorTurno, indicadorRedElectrica);
    }
}
