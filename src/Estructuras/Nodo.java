package Estructuras;

public class Nodo {
    private String dato;
    private Nodo next;

    public Nodo (String dato) {
        this.dato = dato;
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

}
