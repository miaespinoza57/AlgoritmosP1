package com.example.guisolitario.solitaire;

//import DeckOfCards.CartaInglesa;
//import DeckOfCards.Palo;

import com.example.guisolitario.DeckOfCards.CartaInglesa;
import com.example.guisolitario.DeckOfCards.Palo;
import com.example.guisolitario.Mov;
import com.example.guisolitario.Pila;

import java.util.ArrayList;
/**
 * Juego de solitario.
 *
 * @author (Cecilia Curlango Rosas)
 * @version (2025-2)
 */
public class SolitaireGame {
    ArrayList<TableauDeck> tableau = new ArrayList<>();
    ArrayList<FoundationDeck> foundation = new ArrayList<>();
    FoundationDeck lastFoundationUpdated;
    DrawPile drawPile;
    WastePile wastePile;

    Pila<Mov> historial = new Pila<>();
    public SolitaireGame() {
        drawPile = new DrawPile();
        wastePile = new WastePile();

        createTableaux();
        createFoundations();
        wastePile.addCartas(drawPile.retirarCartas());
    }

    /**
     * Move cards from Waste pile to Draw Pile.
     */   //del WastePile emptypile necesita modificar
    public void reloadDrawPile() {
        Pila<CartaInglesa> cards = wastePile.emptyPile();
        drawPile.recargar(cards);
    }

    /**
     * Move cards from Draw pile to Waste Pile.
     */
    public void drawCards() {
        Pila<CartaInglesa> cards = drawPile.retirarCartas();
        wastePile.addCartas(cards);
    }

    /**
     * Tomar la carta del Waste pile y ponerla en el tableau
     *
     * @param tableauDestino donde se coloca la carta
     * @return true si se pudo hacer el movimiento, false si no
     */
    public boolean moveWasteToTableau(int tableauDestino) {
        boolean movimientoRealizado = false;
        TableauDeck destino = tableau.get(tableauDestino - 1);
        if (moveWasteToTableau(destino)) {
            // Registrar el movimiento en el historial
            CartaInglesa carta = destino.verUltimaCarta(); // la carta que se acaba de mover
            ArrayList<CartaInglesa> lista = new ArrayList<>();
            lista.add(carta);
            historial.push(new Mov("WASTE_TO_TABLEAU", 0, tableauDestino, lista));
            movimientoRealizado = true;
            System.out.println("Intentando mover del waste al tableau " + tableauDestino + ": " + movimientoRealizado);
        }
        return movimientoRealizado;
    }

    /**
     * Tomar varias cartas del Tableau fuente y colocarlas en el
     * Tableau destino.
     *
     * @param tableauFuente  de donde se toma la carta (1-7)
     * @param tableauDestino donde se coloca la carta (1-7)
     * @return true si se pudo hacer el movimiento, false si no
     */
    public boolean moveTableauToTableau(int tableauFuente, int tableauDestino) {
        boolean movimientoRealizado = false;
        TableauDeck fuente = tableau.get(tableauFuente - 1);
        if (!fuente.isEmpty()) {
            TableauDeck destino = tableau.get(tableauDestino - 1);

            int valorQueDebeTenerLaCartaInicialDeLaFuente;
            CartaInglesa cartaUltimaDelDestino; // aqui se coloca la fuente
            if (!destino.isEmpty()) {
                // si hay cartas en el destino, la ultima y primer debe concordar
                cartaUltimaDelDestino = destino.verUltimaCarta();
                valorQueDebeTenerLaCartaInicialDeLaFuente = cartaUltimaDelDestino.getValor() - 1;
            } else {
                // si el destino está vacío, solo puede colocar rey
                valorQueDebeTenerLaCartaInicialDeLaFuente = 13;
            }
            // ver que carta es la del inicio del bloque
            CartaInglesa cartaInicialDePrueba = fuente.viewCardStartingAt(valorQueDebeTenerLaCartaInicialDeLaFuente);
            if (cartaInicialDePrueba != null && destino.sePuedeAgregarCarta(cartaInicialDePrueba)) {
                ArrayList<CartaInglesa> cartas = fuente.removeStartingAt(valorQueDebeTenerLaCartaInicialDeLaFuente);
                if (destino.agregarBloqueDeCartas(cartas)) {
                    if (!fuente.isEmpty()) {
                        // Voltear la carta que se destapa en el Tableau
                        fuente.verUltimaCarta().makeFaceUp();
                    }
                    // Registrar el movimiento en el historial
                    historial.push(new Mov("TABLEAU_TO_TABLEAU", tableauFuente, tableauDestino, new ArrayList<>(cartas)));
                    movimientoRealizado = true;
                }
            }

        }

        return movimientoRealizado;
    }

    /**
     * Tomar la carta de Tableau y colocarla en el Foundation.
     *
     * @param numero de tableau donde se moverá la carta (1-7)
     * @return true si se pudo move la carta, false si no
     */
    public boolean moveTableauToFoundation(int numero) {
        boolean movimientoRealizado = false;

        TableauDeck fuente = tableau.get(numero - 1);
        CartaInglesa carta = fuente.removerUltimaCarta();
        if (moveCartaToFoundation(carta)) {
            movimientoRealizado = true;
            if (!fuente.isEmpty()) {
                fuente.verUltimaCarta().makeFaceUp();
            }
            // Registrar el movimiento en el historial
            ArrayList<CartaInglesa> lista = new ArrayList<>();
            lista.add(carta);
            historial.push(new Mov("TABLEAU_TO_FOUNDATION", numero, carta.getPalo().ordinal(), lista));
        } else {
            // regresar la carta al tableau porque no se puede hacer el movimiento
            // Antes de regresarla, debemos tapar la carta que se destapó al remover (si existe)
            if (!fuente.isEmpty()) {
                fuente.verUltimaCarta().makeFaceDown();
            }
            fuente.agregarCarta(carta);
        }
        return movimientoRealizado;
    }

    /**
     * Tomar la carta de Waste y colocarla en el Tableau.
     *
     * @param tableau donde se moverá la carta
     * @return true si se pudo move la carta, false si no
     */
    public boolean moveWasteToTableau(TableauDeck tableau) {
        boolean movimientoRealizado = false;

        CartaInglesa carta = wastePile.verCarta();
        if (moveCartaToTableau(carta, tableau)) {
            // si es movimiento válido, elimina la carta de la pila
            carta = wastePile.getCarta();
            movimientoRealizado = true;
        }
        return movimientoRealizado;
    }

    /**
     * Tomar una carta de Waste y ponerla en una de las Foundations.
     *
     * @return true si se pudo hacer el movimiento.
     */
    public boolean moveWasteToFoundation() {
        boolean movimientoRealizado = false;

        CartaInglesa carta = wastePile.verCarta();
        if (moveCartaToFoundation(carta)) {
            // si es movimiento válido, elimina la carta de la pila
            carta = wastePile.getCarta();
            // Registrar el movimiento en el historial
            ArrayList<CartaInglesa> lista = new ArrayList<>();
            lista.add(carta);
            historial.push(new Mov("WASTE_TO_FOUNDATION", 0, carta.getPalo().ordinal(), lista));
            movimientoRealizado = true;
        }
        return movimientoRealizado;
    }

    /**
     * Coloca la carta recibida en el Tableau recibido.
     *
     * @param carta   a colocar
     * @param destino Tableau que recibe la carta.
     * @return true si se pudo hacer el movimiento, false si no
     */
    private boolean moveCartaToTableau(CartaInglesa carta, TableauDeck destino) {
        return destino.agregarCarta(carta);
    }

    /**
     * Coloca la carta recibida en el Foundation correspondiente.
     *
     * @param carta a colocar
     * @return true si se pudo hacer el movimiento, false si no.
     */
    private boolean moveCartaToFoundation(CartaInglesa carta) {
        int cualFoundation = carta.getPalo().ordinal();
        FoundationDeck destino = foundation.get(cualFoundation);
        lastFoundationUpdated = destino;
        return destino.agregarCarta(carta);
    }

    /**
     * Determina si se terminó el juego. El juego se
     * termina cuando todas las cartas están en Foundation
     *
     * @return true si se terminó el juego
     */
    public boolean isGameOver() {
        boolean gameOver = true;
        for (FoundationDeck foundation : foundation) {
            if (foundation.estaVacio()) {
                gameOver = false;
            } else {
                CartaInglesa ultimaCarta = foundation.getUltimaCarta();
                // si la última carta no es rey, no se ha terminado
                if (ultimaCarta.getValor() != 13) {
                    gameOver = false;
                }
            }
        }
        return gameOver;
    }

    private void createFoundations() {
        for (Palo palo : Palo.values()) {
            foundation.add(new FoundationDeck(palo));
        }
    }

    private void createTableaux() {
        for (int i = 0; i < 7; i++) {
            TableauDeck tableauDeck = new TableauDeck();
            tableauDeck.inicializar(drawPile.getCartas(i + 1));
            tableau.add(tableauDeck);
        }
    }

    public DrawPile getDrawPile() {
        return drawPile;
    }

    public ArrayList<TableauDeck> getTableau() {
        return tableau;
    }

    public WastePile getWastePile() {
        return wastePile;
    }

    public FoundationDeck getLastFoundationUpdated() {
        return lastFoundationUpdated;
    }
    public ArrayList<FoundationDeck> getFoundations() {
        return foundation;
    }

    /**
     * Deshace el último movimiento realizado.
     */
    public void undo() {
        if (historial.pilaVacia()) {
            System.out.println("No hay movimientos para deshacer");
            return;
        }

        Mov mov = historial.pop();

        switch (mov.tipo) {
            case "WASTE_TO_TABLEAU":
                // La carta está en el tableau destino (última)
                TableauDeck tabDest = tableau.get(mov.destino - 1);
                CartaInglesa carta = tabDest.removerUltimaCarta();
                // Devolverla al waste
                Pila<CartaInglesa> pilaTemp = new Pila<>();
                pilaTemp.push(carta);
                wastePile.addCartas(pilaTemp);
                break;

            case "TABLEAU_TO_TABLEAU":

            TableauDeck origen = tableau.get(mov.origen - 1);
            TableauDeck destino = tableau.get(mov.destino - 1);

            for (int i = 0; i < mov.cartas.size(); i++) {
                destino.removerUltimaCarta();
            }

            if (!origen.isEmpty()) {
                origen.verUltimaCarta().makeFaceDown();
            }

            origen.getCards().addAll(mov.cartas);

            break;

            case "TABLEAU_TO_FOUNDATION":
                int indiceFoundation = mov.destino; // en este tipo, destino es el ordinal del palo
                FoundationDeck f = foundation.get(indiceFoundation);
                CartaInglesa cartaF = f.removerUltimaCarta();
                TableauDeck tabOrigen = tableau.get(mov.origen - 1);

                tabOrigen.agregarCarta(cartaF);
                break;

            case "WASTE_TO_FOUNDATION":
                int idxF = mov.destino;
                FoundationDeck f2 = foundation.get(idxF);
                CartaInglesa cartaW = f2.removerUltimaCarta();
                // Devolverla al waste
                Pila<CartaInglesa> tempW = new Pila<>();
                tempW.push(cartaW);
                wastePile.addCartas(tempW);
                break;
        }
        System.out.println("Undo ejecutado: " + mov.tipo);
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        // add foundations
        str.append("Foundation\n");
        for (FoundationDeck foundationDeck : foundation) {
            str.append(foundationDeck);
            str.append("\n");
        }

        // add tableaux
        str.append("\nTableaux\n");
        int tableauNumber = 1;
        for (TableauDeck tableauDeck : tableau) {
            str.append(tableauNumber + " ");
            str.append(tableauDeck);
            str.append("\n");
            tableauNumber++;
        }
        str.append("Waste\n");
        str.append(wastePile);
        str.append("\nDraw\n");
        str.append(drawPile);
        return str.toString();
    }
}