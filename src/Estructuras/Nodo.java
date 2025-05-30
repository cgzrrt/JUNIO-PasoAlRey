package Estructuras;

public class Nodo {
    private String dato;
    private double heuristica;
    private Nodo next;

    public Nodo (String dato, double heuristica) {
        this.dato = dato;
        this.heuristica = heuristica;
        next = null;
    }

    public void setNext (Nodo nodo) {
        next = nodo;
    }

    public Nodo getNext () {
        return next;
    }

    public String getDato() {
        return dato;
    }

    public double getHeuristica() {
        return heuristica;
    }

}
