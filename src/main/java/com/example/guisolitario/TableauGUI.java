package com.example.guisolitario;
/*
Dibuja las 7 columnas del tablero
 */
import com.example.guisolitario.DeckOfCards.CartaInglesa;
import com.example.guisolitario.solitaire.SolitaireGame;
import javafx.scene.layout.Pane;
import java.util.function.BiConsumer;

public class TableauGUI {

    private Pane parent;
    private Pane[] columnas = new Pane[7];//arreglo de column

    public TableauGUI(Pane parent) {
        this.parent = parent;
//ubicacion
        double xInicial = 330;
        double yInicial = 230;
        double separacion = 120;

        for (int i = 0; i < 7; i++) {
            Pane columnaPane = new Pane();
            columnaPane.setLayoutX(xInicial + (i * separacion));
            columnaPane.setLayoutY(yInicial);
            columnas[i] = columnaPane;
            parent.getChildren().add(columnaPane);
        }
    }

    public void actualizar(SolitaireGame game,BiConsumer<Integer, CartaGUI> clickHandler) {
        // recorre las 7 columnas
        for (int i = 0; i < 7; i++) {
            Pane columnaPane = columnas[i];
            columnaPane.getChildren().clear(); // limpia cartas anteriores
//con las cartas reales hace el get
            var cartasColumna = game.getTableau().get(i).getCards();
            int columnaActual = i + 1;
            double y = 0;

            if (cartasColumna.isEmpty()) {// si la columna esta vacia
                CartaGUI espacio = new CartaGUI(null);//crea el espacio vacio para poder poner k
                espacio.setOpacity(0.4);
                espacio.setOnAction(e ->
                        clickHandler.accept(columnaActual, espacio));
                columnaPane.getChildren().add(espacio);
            } else {
// recorre cada carta de la columna
                for (int j = 0; j < cartasColumna.size(); j++) {
                    CartaInglesa carta = cartasColumna.get(j);
                    CartaGUI cartaGUI = new CartaGUI(carta);
                    cartaGUI.setLayoutY(y);
                    int finalI = i + 1;
                    // evento de click en carta
                    cartaGUI.setOnAction(e -> clickHandler.accept(finalI, cartaGUI));
                    columnaPane.getChildren().add(cartaGUI);
                    // separacion distinta segun si esta boca arriba
                    if (carta.isFaceup()) {
                        y += 35;
                    } else {
                        y += 15; // cartas boca abajo más juntas
                    }
                }
            }
        }
    }
}