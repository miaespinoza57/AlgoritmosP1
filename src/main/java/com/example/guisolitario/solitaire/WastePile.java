package com.example.guisolitario.solitaire;

import com.example.guisolitario.DeckOfCards.CartaInglesa;
import com.example.guisolitario.Pila;

import java.util.ArrayList;
/**
 * Modela el montículo donde se colocan las cartas
 * que se extraen de Draw pile.
 *
 * @author (Cecilia Curlango Rosas)
 * @version (2025-2)
 */
public class WastePile {
    //private ArrayList<CartaInglesa> cartas;
private Pila<CartaInglesa> cartas;
    public WastePile() {
        cartas = new Pila<>();
    }

    public void addCartas(Pila<CartaInglesa> nuevas){

        while(!nuevas.pilaVacia()){
            cartas.push(nuevas.pop());
        }

    }

    public Pila<CartaInglesa> emptyPile(){
        Pila<CartaInglesa> pile = new Pila<>();

        while (!cartas.pilaVacia()) {
            pile.push(cartas.pop());
        }

        return pile;
    }

    /**
     *
     * Obtener la última carta sin removerla.
     * @return Carta que está encima. Si está vacía, es null.
     */
    public CartaInglesa verCarta() {
        return cartas.peek();
    }
    public CartaInglesa getCarta() {
        return cartas.pop();
    }

    @Override
    public String toString() {
        if (cartas.pilaVacia()) {
            return "---";
        }

        CartaInglesa regresar = cartas.peek();
        regresar.makeFaceUp();
        return regresar.toString();
    }

    public boolean hayCartas() {
        return !cartas.pilaVacia();
    }
}
