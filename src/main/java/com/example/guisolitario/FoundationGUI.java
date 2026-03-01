package com.example.guisolitario;
/*
clase para las foundatios
 */
import com.example.guisolitario.solitaire.FoundationDeck;
import com.example.guisolitario.solitaire.SolitaireGame;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import java.util.function.Consumer;

public class FoundationGUI {

    private CartaGUI[] foundationsGUI = new CartaGUI[4];

    public FoundationGUI(Pane parent, SolitaireGame game, Consumer<Integer> moverHandler) {
        double xFoundation = 700;
        double yFoundation = 40;
        double separacion = 120;

        for (int i = 0; i < 4; i++) {
            int index = i;
            CartaGUI espacio = new CartaGUI(null);

// Cambiar imagen inicial por foundation.png
            Image imagenFoundation = new Image(
                    getClass().getResource("/com/example/guisolitario/imagenes/foundation.png")
                            .toExternalForm()
            );

            ImageView vista = new ImageView(imagenFoundation);
            vista.setFitWidth(100);
            vista.setPreserveRatio(true);
// asigna imagen al boton
            espacio.setGraphic(vista);
            espacio.setStyle("-fx-background-color: transparent;");
            // posicion en pantalla
            espacio.setLayoutX(xFoundation + (i * separacion));
            espacio.setLayoutY(yFoundation);
            // evento para mover carta a foundation
            espacio.setOnAction(e -> moverHandler.accept(index));

            foundationsGUI[i] = espacio;
            parent.getChildren().add(espacio);
        }
    }

    public void actualizar(SolitaireGame game) {
        for (int i = 0; i < 4; i++) {
            FoundationDeck foundation = game.getFoundations().get(i);
            // si esta vacia muestra imagen base
            if (foundation.estaVacio()) {
                Image imagenFoundation = new Image(
                        getClass().getResource("/com/example/guisolitario/imagenes/foundation.png").toExternalForm()
                );
                ((ImageView) foundationsGUI[i].getGraphic()).setImage(imagenFoundation);
            } else {// muestra la ultima carta
                foundationsGUI[i].actualizarCarta(foundation.getUltimaCarta());
            }}
    }
}