package Estructuras;

public class LinkedList {
    Nodo head = null;
    Nodo tail = null;

    void addNode (String dato, double heuristica) {
        Nodo newNodo = new Nodo(dato, heuristica);

        if (head == null) {
            head = newNodo;
            tail = newNodo;
        }
        else {
            tail.setNext(newNodo);
            tail = newNodo;
        }
    }

    void mostrarNodos ( ) {
        Nodo actual = head;

        if (head == null) {
            System.out.println("La lista está vacía");
        } else {
            while (actual != null) {
                System.out.print(actual.getDato() + " ");
                actual = actual.getNext();
            }
        }
        System.out.println("");
    }

    int contarNodos() {
        int nodos = 0;
        Nodo actual = head;

        while (actual != null) {
            nodos++;
            actual = actual.getNext();
        }

        return nodos;
    }
}
