package Estructuras;

import PasoAlRey.Tablero;

public class Nodo {
    private String dato;
    private double heuristica;
    private Tablero estado;
    private Nodo padre;

    public Nodo (String dato, double heuristica, Tablero t) {
        this.dato = dato;
        this.heuristica = heuristica;
        estado = t;
        padre = null;
    }

    public void setPadre (Nodo nodo) {
        padre = nodo;
    }

    public Nodo getPadre () {
        return padre;
    }

    public String getDato() {
        return dato;
    }

    public double getHeuristica() {
        return heuristica;
    }

    public Tablero getTablero() {
        return estado;
    }

    @Override
    public String toString() {
        return "Nodo(" + dato + ", " + heuristica + ") ";
    }
}
