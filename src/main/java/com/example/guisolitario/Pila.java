package com.example.guisolitario;

public class Pila<T> {

    private T[] pila;
    private int tope;

    public Pila(){
        pila = (T[]) new Object[60];
        tope = -1;
    }

    public Pila(int cantidad){
        pila = (T[]) new Object[cantidad];
        tope = -1;
    }

    public boolean pilaLlena(){
        return tope == pila.length - 1;
    }

    public boolean pilaVacia(){
        return tope == -1;
    }

    public void push(T dato){
        if(pilaLlena()){
            System.out.println("Pila llena");
        } else {
            tope++;
            pila[tope] = dato;
            System.out.println("Elemento insertado: " + dato);
        }
    }

    public T pop() {
        if (pilaVacia()) {
            System.out.println("Pila vacía");
            return null;
        } else {
            T dato = pila[tope];
            pila[tope] = null;
            tope--;
            return dato;
        }
    }

    public T peek() {
        if (pilaVacia()) {
            System.out.println("Pila vacía");
            return null;
        } else {
            return pila[tope];
        }
    }


}
