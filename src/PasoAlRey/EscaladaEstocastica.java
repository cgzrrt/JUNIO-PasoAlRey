package PasoAlRey;

import java.util.ArrayList;
import java.util.List;

public class EscaladaEstocastica {
    private List<String> listaMovimientos = new ArrayList<>();
    private List<Tablero> listaTablerosSolucion = new ArrayList<>();
    private static final double ALFA = 1.0; //mejora minima requerida

    public void resolver (Tablero inicial) {

        // tiempo inicial de ejecucion
        long horaInicio = System.nanoTime();

        Tablero actual = inicial;
        int pasos = 0;
        int maxPasos = 1000;
        int nNodos = 0;

        System.out.println("Tablero inicial: ");
        actual.mostrarTablero();

        System.out.println("H inicial: " + heuristica(actual));

        boolean solucionado = false;

        while (pasos < maxPasos && !actual.reyConHueco()) {
            List<Tablero> sucesores = ControlMovimiento.generarSucesores(actual);	// generamos todos los posibles caminos a tomar


            if (sucesores.isEmpty()) { // si no hay ningun camino posible
                System.out.println("No hay movimientos posibles.");
                break;
            }

            Tablero mejorSucesor = null;
            double mejorHeuristica = heuristica(actual);

            for (Tablero t : sucesores) { // comparamos la heuristica de los sucesores con la h actual
                double h = heuristica(t);
                if ((mejorHeuristica - h) >= ALFA || h < mejorHeuristica) { //heuristica con mejora en h
                    mejorHeuristica = h;
                    mejorSucesor = t;

                    break; // escalada simple: encontramos una heuristica mejor, cogemos ese camino
                }

                nNodos++;
            }

            if (mejorSucesor == null) {
                System.out.println("No se encontró mejor sucesor.");
                break;
            }

            actual = mejorSucesor;
            listaMovimientos.add(actual.getPosicionHueco());
            listaTablerosSolucion.add(actual);

            pasos++;

            System.out.println("Pasos: " + pasos + ", heuristica: " + mejorHeuristica);
            actual.mostrarTablero();

            if (actual.reyConHueco()) {
                solucionado = true;
                actual = ControlMovimiento.cambiarReyYObjetivo(actual);
                //listaMovimientos.add(actual.getPosicionHueco());
                listaTablerosSolucion.add(actual);
                pasos++;
            }
        }

        // mostrar pasos hueco:
        System.out.print("Movimientos realizados por el hueco: ");
        mostrarMovimientosHueco();
        System.out.println("\nNodos generados: " + nNodos);
        System.out.println("Pasos establecidos para intentar llegar al objetivo: " + pasos);

        if (solucionado) {
            System.out.println("\n####Solución encontrada####");
        }
        // tiempo final ejecucion
        long horaFin = System.nanoTime();

        System.out.println("\nTiempo de ejecución: " + (horaFin-horaInicio)/1e6 + " ms");

    }

    private void mostrarMovimientosHueco () {
        for (int i = 0; i < listaMovimientos.size(); i++) {
            System.out.print(listaMovimientos.get(i) + " ");
        }
    }

    private double heuristica(Tablero t) {
        return (Math.abs (t.getPosicion("R")[0] - t.getPosicion("O")[0]) +
                Math.abs(t.getPosicion("R")[1] - t.getPosicion("O")[1])) +
                (Math.abs(t.getPosicion("H")[0] - t.getPosicion("O")[0]) +
                        Math.abs(t.getPosicion("H")[1] - t.getPosicion("O")[1])*0.5);
    }
}

