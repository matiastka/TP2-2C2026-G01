package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.unidades.mechs.Mech;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Artilleria;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Canon;
import edu.fiuba.algo3.modelo.unidades.mechs.unidadesMech.Combate;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class AudioJuego {
    private static final String RUTA_SONIDOS = "/edu/fiuba/algo3/sonidos/";
    private static final String MUSICA_EN_JUEGO = "musicaEnJuego.mp3";
    private static final String ATAQUE_CANON = "ataquecanon.wav";
    private static final String ATAQUE_ARTILLERIA = "ataqueArtilleria.wav";
    private static final String MUERTE_VEK = "muertevek.wav";

    private final List<MediaPlayer> efectosActivos = new ArrayList<>();
    private MediaPlayer musica;

    public void iniciarMusica() {
        if (this.musica != null) {
            return;
        }
        this.musica = crearReproductor(MUSICA_EN_JUEGO);
        this.musica.setCycleCount(MediaPlayer.INDEFINITE);
        this.musica.setOnError(() -> {
            reportarError(MUSICA_EN_JUEGO, this.musica);
            if (this.musica != null) {
                this.musica.dispose();
                this.musica = null;
            }
        });
        this.musica.play();
    }

    public void reproducirAtaque(Mech mech) {
        if (mech instanceof Canon) {
            reproducirEfecto(ATAQUE_CANON);
        } else if (mech instanceof Artilleria || mech instanceof Combate) {
            reproducirEfecto(ATAQUE_ARTILLERIA);
        }
    }

    public void reproducirMuerteVek() {
        reproducirEfecto(MUERTE_VEK);
    }

    public void detener() {
        if (this.musica != null) {
            this.musica.stop();
            this.musica.dispose();
            this.musica = null;
        }
        for (MediaPlayer efecto : this.efectosActivos) {
            efecto.stop();
            efecto.dispose();
        }
        this.efectosActivos.clear();
    }

    private void reproducirEfecto(String nombreArchivo) {
        MediaPlayer reproductor = crearReproductor(nombreArchivo);
        this.efectosActivos.add(reproductor);
        reproductor.setOnEndOfMedia(() -> finalizarEfecto(reproductor));
        reproductor.setOnError(() -> {
            reportarError(nombreArchivo, reproductor);
            finalizarEfecto(reproductor);
        });
        reproductor.play();
    }

    private MediaPlayer crearReproductor(String nombreArchivo) {
        URL recurso = AudioJuego.class.getResource(RUTA_SONIDOS + nombreArchivo);
        if (recurso == null) {
            throw new IllegalStateException("No se encontro el recurso de audio: " + nombreArchivo);
        }
        return new MediaPlayer(new Media(recurso.toExternalForm()));
    }

    private void finalizarEfecto(MediaPlayer reproductor) {
        this.efectosActivos.remove(reproductor);
        reproductor.dispose();
    }

    private void reportarError(String nombreArchivo, MediaPlayer reproductor) {
        System.err.println("No se pudo reproducir " + nombreArchivo + ": " + reproductor.getError());
    }
}
