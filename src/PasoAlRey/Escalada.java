package PasoAlRey;

import java.util.*;

public class Escalada {

    private List<String> listaMovimientos = new ArrayList<>();
    private List<Tablero> listaTablerosSolucion = new ArrayList<>();

    public void resolver (Tablero inicial) {

        // tiempo inicial de ejecucion
        long horaInicio = System.nanoTime();

        Tablero actual = inicial;
        int pasos = 0;
        int nNodos = 0;
        int maxPasos = 1000;

        System.out.println("Tablero inicial: ");
        actual.mostrarTablero();

        System.out.println("H inicial: " + heuristica(actual));

        boolean solucionado = false;

        while (pasos < maxPasos && !actual.reyConObjetivo()) {
            List<Tablero> sucesores = ControlMovimiento.generarSucesores(actual);    // generamos todos los posibles caminos a tomar
            nNodos += sucesores.size();

            if (sucesores.isEmpty()) { // si no hay ningun camino posible
                System.out.println("No hay movimientos posibles.");
                break;
            }

            Tablero mejorSucesor = null;
            // double heurActual = heuristica(actual);
            double mejorHeuristica = heuristica(actual);

            for (Tablero t : sucesores) { // comparamos la heuristica de los sucesores con la h actual
                double h = heuristica(t);
                if (h < mejorHeuristica) {
                    mejorHeuristica = h;
                    mejorSucesor = t;

                    break; // escalada simple: encontramos una heuristica mejor, cogemos ese camino
                }
            }

            if (mejorSucesor == null) {
                System.out.println("\n####No se encontró mejor sucesor.####");
                break;
            }

            actual = mejorSucesor;
            listaMovimientos.add(actual.getCoordenada("H"));
            listaTablerosSolucion.add(actual);

            pasos++;

//            System.out.println("Pasos: " + pasos + ", heuristica: " + mejorHeuristica);
//            actual.mostrarTablero();

            if (actual.reyConObjetivo()) {
                solucionado = true;
                listaMovimientos.add(actual.getCoordenada("R"));
                actual = ControlMovimiento.cambiarReyYObjetivo(actual);
                listaTablerosSolucion.add(actual);
                pasos++;
                nNodos++;
            }
        }

        // mostrar pasos hueco:
//        System.out.print("Movimientos realizados por el hueco: ");
//        mostrarMovimientosHueco();


        if (solucionado) {
            System.out.println("\n#### Solución encontrada ####");
            // mostrar estados
            for (int i = 0; i < listaTablerosSolucion.size(); i++) {
                System.out.println("Paso: " + (i+1));
                System.out.println("Heurística: " + heuristica(listaTablerosSolucion.get(i)));
                listaTablerosSolucion.get(i).mostrarTablero();
            }
            // mostrar lista movimientos
            System.out.print("\nSecuencia de movimientos: ");
            mostrarMovimientos();
        } else {
            System.out.print("\n#### No se pudo alcanzar una solución ####");
        }

        // numero de nodos generados
        System.out.println("\nNodos generados: " + nNodos);

        // tiempo final ejecucion
        long horaFin = System.nanoTime();
        System.out.println("Tiempo de ejecución: " + (horaFin-horaInicio)/1e6 + " ms");

    }

    private void mostrarMovimientos () {
        for (int i = 0; i < listaMovimientos.size(); i++) {
            System.out.print(listaMovimientos.get(i) + " ");
        }
    }

    private double heuristica(Tablero t) {
        return (Math.abs (t.getPosicion("R")[0] - t.getPosicion("O")[0]) + Math.abs(t.getPosicion("R")[1] - t.getPosicion("O")[1])) +
                (Math.abs(t.getPosicion("H")[0] - t.getPosicion("O")[0]) + Math.abs(t.getPosicion("H")[1] - t.getPosicion("O")[1])*0.5);
    }
}