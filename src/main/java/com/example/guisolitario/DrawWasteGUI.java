package com.example.guisolitario;
/*
 clase que maneja el mazo y el descarte en pantalla
 */
import com.example.guisolitario.DeckOfCards.CartaInglesa;
import com.example.guisolitario.solitaire.SolitaireGame;
import javafx.scene.layout.Pane;
import java.util.function.Consumer;

public class DrawWasteGUI {

    private CartaGUI cartaMazoGUI;//boton boca abajo
    private CartaGUI cartaDescarteGUI;//carta volteada
    //  crea mazo y descarte
    public DrawWasteGUI(Pane parent, SolitaireGame game, Runnable actualizarCallback, Consumer<CartaGUI> wasteSelectHandler) {
        cartaMazoGUI = new CartaGUI(null);
        cartaMazoGUI.setLayoutX(50);
        cartaMazoGUI.setLayoutY(150);
        cartaMazoGUI.setOnAction(e -> {
            if (game.getDrawPile().hayCartas()) {
                // si hay cartas roba
                game.drawCards();
            } else { // si no hay cartas reinicia el mazo
                game.reloadDrawPile();
            }
            actualizarCallback.run();
        });

        cartaDescarteGUI = new CartaGUI(null);
        cartaDescarteGUI.setLayoutX(150);
        cartaDescarteGUI.setLayoutY(150);
        // evento al hacer click en descarte
        cartaDescarteGUI.setOnAction(e -> {
            if (game.getWastePile().hayCartas()) {// si hay carta en descarte la selecciona
                wasteSelectHandler.accept(cartaDescarteGUI);
            }
        });

        parent.getChildren().addAll(cartaMazoGUI, cartaDescarteGUI);
    }

    public void actualizar(SolitaireGame game) {
        // actualiza mazo
        cartaMazoGUI.actualizarCarta(
                game.getDrawPile().hayCartas()
                        ? new CartaInglesa(0,null,null)// muestra reverso
                        : null);
        // actualiza descarte con carta real
        cartaDescarteGUI.actualizarCarta(game.getWastePile().hayCartas() ? game.getWastePile().verCarta() : null);
    }
    // devuelve la carta visual del descarte
    public CartaGUI getCartaDescarteGUI() {
        return cartaDescarteGUI;
    }
}