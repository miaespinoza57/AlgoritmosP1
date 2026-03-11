package com.example.guisolitario.solitaire;


import com.example.guisolitario.DeckOfCards.CartaInglesa;
import com.example.guisolitario.DeckOfCards.Mazo;
import com.example.guisolitario.Pila;

import java.util.ArrayList;
//import DeckOfCards.CartaInglesa;
/**
 * Modela un mazo de cartas de solitario.
 * @author Cecilia Curlango
 * @version 2025
 */
public class DrawPile {
   // private ArrayList<CartaInglesa> cartas;
   private Pila<CartaInglesa> cartas;
    private int cuantasCartasSeEntregan = 3;

    public DrawPile() {
        cartas = new Pila<>();
        Mazo mazo = new Mazo();
        ArrayList<CartaInglesa> lista = mazo.getCartas();
        for (CartaInglesa c : lista) {
            cartas.push(c);
        }
        setCuantasCartasSeEntregan(3);
    }

    /**
     * Establece cuantas cartas se sacan cada vez.
     * Puede ser 1 o 3 normalmente.
     * @param cuantasCartasSeEntregan
     */
    public void setCuantasCartasSeEntregan(int cuantasCartasSeEntregan) {
        this.cuantasCartasSeEntregan = cuantasCartasSeEntregan;
    }

    /**
     * Regresa la cantidad de cartas que se sacan cada vez.
     * @return cantidad de cartas que se entregan
     */
    public int getCuantasCartasSeEntregan() {
        return cuantasCartasSeEntregan;
    }

    /**
     * Retirar una cantidad de cartas. Este método se utiliza al inicio
     * de una partida para cargar las cartas de los tableaus.
     * Si se tratan de remover más cartas de las que hay,
     * se provocará un error.
     *
     * @param cantidad de cartas que se quieren a retirar
     * @return cartas retiradas
     */
    public Pila<CartaInglesa> getCartas(int cantidad) {
        Pila<CartaInglesa> retiradas = new Pila<>();

        for (int i = 0; i < cantidad; i++) {
            retiradas.push(cartas.pop());
        }

        return retiradas;
    }

    /**
     * Retira y entrega las cartas del monton. La cantidad que retira
     * depende de cuántas cartas quedan en el montón y serán hasta el máximo
     * que se configuró inicialmente.
     *
     * @return Cartas retiradas.
     */
//    public ArrayList<CartaInglesa> retirarCartas() {
//        ArrayList<CartaInglesa> retiradas = new ArrayList<>();
//        int maximoARetirar = cartas.size() < cuantasCartasSeEntregan ? cartas.size() : cuantasCartasSeEntregan;
//
//        for (int i = 0; i < maximoARetirar; i++) {
//            CartaInglesa retirada = cartas.remove(0);
//            retirada.makeFaceUp();
//            retiradas.add(retirada);
//        }
//        return retiradas;
//    }
    public Pila<CartaInglesa> retirarCartas() {

        Pila<CartaInglesa> retiradas = new Pila<>();
        int contador = 0;
        while (!cartas.pilaVacia() && contador < cuantasCartasSeEntregan) {

            CartaInglesa retirada = cartas.pop();
            retirada.makeFaceUp();
            retiradas.push(retirada);
            contador++;
        }
        return retiradas;
    }

    /**
     * Indica si aún quedan cartas para entregar.
     * @return true si hay cartas, false si no.
     */
    public boolean hayCartas() {
        return !cartas.pilaVacia();
    }
    public CartaInglesa verCarta() {

        if (!cartas.pilaVacia()) {
            return cartas.peek();
        }

        return null;
    }
    /**
     * Agrega las cartas recibidas al monton y las voltea
     * para que no se vean las caras.
     * @param cartasAgregar cartas que se agregan
     */
    public void recargar(Pila<CartaInglesa> cartasAgregar) {

        while (!cartasAgregar.pilaVacia()) {

            CartaInglesa c = cartasAgregar.pop();
            c.makeFaceDown();

            cartas.push(c);
        }
    }

    @Override
    public String toString() {
        if (cartas.pilaVacia()) {
            return "-E-";
        }
        return "@";
    }
}
