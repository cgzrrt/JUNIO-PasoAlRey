package Estructuras;

import PasoAlRey.Tablero;

public class Nodo {
    private String dato;
    private double heuristica;
    private Tablero estado;
    private Nodo padre;
    private int profundidad;

    public Nodo (String dato, double heuristica, Tablero t) {
        this.dato = dato;
        this.heuristica = heuristica;
        estado = t;
        padre = null;
        profundidad = 0; //si no dicen una profundidad damos por hecho que es el padre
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

    public int getProfundidad() {
        return profundidad;
    }

    public void setProfundidad(int profundidad) {
        this.profundidad = profundidad;
    }

    @Override
    public String toString() {
        return "Nodo(" + dato + ", " + heuristica + ") ";
    }
}
