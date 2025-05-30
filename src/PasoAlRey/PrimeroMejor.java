package PasoAlRey;

import java.util.*;
import Estructuras.Nodo;


/*
 PRIMERO MEJOR:

  Guarda en una lista los nodos abiertos que aún no hemos explorado
  En otra guarda los nodos cerrados

  Los guarda ordenados por heurística (menor-mayor)

 */

public class PrimeroMejor {
    // listas que usaremos para guardar información
    LinkedList<Nodo> listaAbiertos = new LinkedList<>();
    LinkedList<Nodo> listaCerrados = new LinkedList<>();
    List<String> listaMovimientosHueco = new ArrayList<>();

    // método de resolución
    public void resolver(Tablero inicial) {

        // tiempo inicial de ejecución
        long horaInicio = System.nanoTime();

        // inicialización
        Tablero actual = inicial;
        int pasos = 0;
        int maxPasos = 1000;
        // nodo actual
        Nodo nodoAct = new Nodo(actual.getPosicionHueco(), heuristica(actual));

        // información incial
        System.out.println("Tablero inicial:");
        actual.mostrarTablero();
        System.out.println("H inicial: " + heuristica(actual));

        while (pasos < maxPasos && !actual.reyConHueco()) {
            List<Tablero> sucesores = ControlMovimiento.generarSucesores(actual);

            for (Tablero t : sucesores) { // para cada sucesor generado

            }
        }
    }

    private double heuristica(Tablero t) {
        return (Math.abs (t.getPosicion("R")[0] - t.getPosicion("O")[0]) + Math.abs(t.getPosicion("R")[1] - t.getPosicion("O")[1])) +
                (Math.abs(t.getPosicion("H")[0] - t.getPosicion("O")[0]) + Math.abs(t.getPosicion("H")[1] - t.getPosicion("O")[1])*0.5);
    }
}
