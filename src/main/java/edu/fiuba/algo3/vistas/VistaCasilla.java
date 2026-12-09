package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Observador;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.ocupante.Ocupante;
import edu.fiuba.algo3.modelo.tablero.ocupante.ReceptorDeOcupante;
import edu.fiuba.algo3.modelo.tablero.emergencias.ReceptorDeEmergencia;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.veks.Vek;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

import java.net.URL;
import java.util.Map;

public class VistaCasilla extends StackPane implements Observador, ReceptorDeOcupante, ReceptorDeEmergencia {
    private static final Map<String, String> ESTILOS_DE_TERRENO = Map.of(
            "Suelo", "-fx-background-color: #81c784;",
            "Agua", "-fx-background-color: #64b5f6;",
            "Acido", "-fx-background-color: #aed581;",
            "Edificio", "-fx-background-color: #b0bec5;",
            "Montana", "-fx-background-color: #a1887f;"
    );
    private static final Map<String, Image> IMAGENES_DE_TERRENO = Map.of(
            "Suelo", cargarImagen("/edu/fiuba/algo3/terrenos/suelo.jpg", 72, 72),
            "Agua", cargarImagen("/edu/fiuba/algo3/terrenos/agua.jpg", 72, 72),
            "Acido", cargarImagen("/edu/fiuba/algo3/terrenos/acido.jpg", 72, 72),
            "Edificio", cargarImagen("/edu/fiuba/algo3/terrenos/edificio.png", 72, 72),
            "Montana", cargarImagen("/edu/fiuba/algo3/terrenos/monta\u00F1a.jpg", 72, 72)
    );
    private static final Map<String, Image> IMAGENES_DE_UNIDAD = Map.of(
            "Combate", cargarImagen("/edu/fiuba/algo3/unidades/combate.png", 48, 48),
            "Canon", cargarImagen("/edu/fiuba/algo3/unidades/canon.png", 48, 48),
            "Artilleria", cargarImagen("/edu/fiuba/algo3/unidades/artilleria.png", 48, 48),
            "Luciernaga", cargarImagen("/edu/fiuba/algo3/unidades/luciernaga.png", 48, 48),
            "Saltador", cargarImagen("/edu/fiuba/algo3/unidades/saltador.png", 48, 48),
            "Avispon", cargarImagen("/edu/fiuba/algo3/unidades/avispon.png", 48, 48)
    );
    private static final Map<String, String> IDENTIFICADORES_DE_UNIDAD = Map.of(
            "Combate", "C",
            "Canon", "A",
            "Artilleria", "R",
            "Luciernaga", "L",
            "Saltador", "S",
            "Avispon", "V"
    );
    private static final Map<String, String> MARCAS_DE_SALUD = Map.of(
            "Sano", "",
            "Contaminado", "*"
    );

    private final Casilla casilla;
    private Ocupante ocupanteAnterior;
    private final Label identificador;
    private final Label vida;
    private final Label emergencia;
    private final ImageView imagenTerreno;
    private final ImageView imagenUnidad;
    private String estiloTerreno;
    private boolean amenazada;
    private boolean destinoValido;
    private boolean objetivoValido;
    private boolean emergenciaActiva;
    private ReceptorDeClicEnCasilla receptor = new SinReceptorDeClicEnCasilla();

    public VistaCasilla(Casilla casilla) {
        this.casilla = casilla;
        this.casilla.agregarObservador(this);
        this.ocupanteAnterior = this.casilla.obtenerOcupante();
        this.ocupanteAnterior.agregarObservador(this);
        this.identificador = new Label("");
        this.vida = new Label("");
        this.emergencia = new Label("");
        this.imagenTerreno = new ImageView();
        this.imagenTerreno.setFitWidth(72);
        this.imagenTerreno.setFitHeight(72);
        this.imagenUnidad = new ImageView();
        this.imagenUnidad.setFitWidth(48);
        this.imagenUnidad.setFitHeight(48);
        this.imagenUnidad.setPreserveRatio(true);

        this.identificador.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: white;");
        this.vida.setStyle("-fx-font-size: 11; -fx-text-fill: white;");
        this.emergencia.setStyle("-fx-font-size: 20; -fx-font-weight: bold; -fx-text-fill: #ff5252;");

        StackPane.setAlignment(this.imagenTerreno, Pos.CENTER);
        StackPane.setAlignment(this.imagenUnidad, Pos.CENTER);
        StackPane.setAlignment(this.vida, Pos.BOTTOM_RIGHT);
        StackPane.setAlignment(this.emergencia, Pos.TOP_LEFT);
        setPrefSize(72, 72);
        getChildren().addAll(
                this.imagenTerreno,
                this.imagenUnidad,
                this.identificador,
                this.vida,
                this.emergencia
        );

        actualizar();
        setOnMouseClicked(new ManejadorClickCasilla(this));
    }

    public void agregarReceptor(ReceptorDeClicEnCasilla receptor) {
        this.receptor = receptor;
    }

    void seleccionar() {
        this.receptor.casillaSeleccionada(this.casilla);
    }

    @Override
    public void actualizar() {
        this.ocupanteAnterior.quitarObservador(this);
        this.ocupanteAnterior = this.casilla.obtenerOcupante();
        this.ocupanteAnterior.agregarObservador(this);

        this.identificador.setText("");
        this.vida.setText("");
        this.emergencia.setText("");
        String nombreTerreno = this.casilla.obtenerTerreno().obtenerNombre();
        this.estiloTerreno = ESTILOS_DE_TERRENO.get(nombreTerreno);
        Image imagenTerreno = IMAGENES_DE_TERRENO.get(nombreTerreno);
        this.imagenTerreno.setImage(imagenTerreno);
        this.imagenTerreno.setVisible(imagenTerreno != null);
        this.casilla.obtenerOcupante().entregarseA(this);
        this.casilla.obtenerEmergencia().entregarseA(this);
        aplicarEstilo();
    }

    public void resaltarAmenaza(boolean resaltar) {
        this.amenazada = resaltar;
        aplicarEstilo();
    }

    public void resaltarDestino(boolean resaltar) {
        this.destinoValido = resaltar;
        aplicarEstilo();
    }

    public void resaltarObjetivo(boolean resaltar) {
        this.objetivoValido = resaltar;
        aplicarEstilo();
    }

    public void limpiarResaltados() {
        this.amenazada = false;
        this.destinoValido = false;
        this.objetivoValido = false;
        aplicarEstilo();
    }

    private void aplicarEstilo() {
        String borde = "-fx-border-color: #263238; -fx-border-width: 2;";
        if (this.amenazada) {
            borde = "-fx-border-color: #ff5252; -fx-border-width: 4;";
        } else if (this.destinoValido) {
            borde = "-fx-border-color: #80deea; -fx-border-width: 4;";
        } else if (this.objetivoValido) {
            borde = "-fx-border-color: #ffeb3b; -fx-border-width: 4;";
        }
        if (this.emergenciaActiva) {
            borde = "-fx-border-color: #ff9800; -fx-border-width: 5;";
        }
        setStyle(this.estiloTerreno + borde);
    }

    @Override
    public void recibirMech(Mech mech) {
        dibujarUnidad(mech);
    }

    @Override
    public void recibirVek(Vek vek) {
        dibujarUnidad(vek);
    }

    @Override
    public void recibirSinOcupante() {
        this.imagenUnidad.setVisible(false);
    }

    @Override
    public void recibirEmergenciaVek() {
        this.emergenciaActiva = true;
        this.emergencia.setText("⚠");
    }

    @Override
    public void recibirSinEmergencia() {
        this.emergenciaActiva = false;
    }

    private void dibujarUnidad(Unidad unidad) {
        String identificador = IDENTIFICADORES_DE_UNIDAD.get(unidad.obtenerNombre());
        String marcaDeSalud = MARCAS_DE_SALUD.get(unidad.obtenerDescripcionSalud());
        Image imagenUnidad = IMAGENES_DE_UNIDAD.get(unidad.obtenerNombre());
        this.imagenUnidad.setImage(imagenUnidad);
        this.imagenUnidad.setVisible(imagenUnidad != null);
        this.identificador.setText(imagenUnidad == null ? identificador + marcaDeSalud : marcaDeSalud);
        this.vida.setText(String.valueOf(unidad.obtenerVida()));
    }

    private static Image cargarImagen(String ruta, int ancho, int alto) {
        URL recurso = VistaCasilla.class.getResource(ruta);
        if (recurso == null) {
            throw new IllegalStateException("No se encontro el recurso: " + ruta);
        }
        Image imagen = new Image(recurso.toExternalForm(), ancho, alto, true, false);
        if (imagen.isError()) {
            throw new IllegalStateException("No se pudo cargar el recurso: " + ruta, imagen.getException());
        }
        return imagen;
    }
}