package com.example.guisolitario;

import com.example.guisolitario.DeckOfCards.CartaInglesa;
import java.util.ArrayList;

public class Mov {

    public String tipo;
    public int origen;
    public int destino;
    public ArrayList<CartaInglesa> cartas;

    public Mov(String tipo, int origen, int destino, ArrayList<CartaInglesa> cartas) {
        this.tipo = tipo;
        this.origen = origen;
        this.destino = destino;
        this.cartas = cartas;
    }
}