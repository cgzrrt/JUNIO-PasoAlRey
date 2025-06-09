package PasoAlRey;

import java.util.*;


public class EscaladaMaxPendiente {

    private List<String> listaMovimientos = new ArrayList<>();
    private List<Tablero> listaTableroSolucion = new ArrayList<>();

    public void resolver (Tablero inicial) {

        // tiempo inicial de ejecucion
        long horaInicio = System.nanoTime();

        Tablero actual = inicial;
        int pasos = 0;
        int nNodos = 0;
        int maxPasos = 1000;
        boolean solucionado = false;

        System.out.println("Tablero inicial: ");
        actual.mostrarTablero();
        listaTableroSolucion.add(actual);  // Guardar estado inicial

        System.out.println("H inicial: " + heuristica(actual));

        while (pasos < maxPasos && !actual.reyConObjetivo()) {
            List<Tablero> sucesores = ControlMovimiento.generarSucesores(actual);

            nNodos += sucesores.size();

            if (sucesores.isEmpty()) {
                System.out.println("No hay movimientos posibles.");
                break;
            }

            Tablero mejorSucesor = null;
            // double heurActual = heuristica(actual);
            double mejorHeuristica = heuristica(actual);

            for (Tablero t : sucesores) {
                double h = heuristica(t);
                if (h < mejorHeuristica) {
                    mejorHeuristica = h;
                    mejorSucesor = t;
                }
            }

            if (mejorSucesor == null) {
                System.out.println("No se encontró mejor sucesor");
                if (!actual.reyConObjetivo()) {
                    break;
                }
            }
            else {
                actual = mejorSucesor;

                // Agregar posición del hueco solo si no es igual a la última registrada
                String nuevaPosicion = actual.getCoordenada("H");
                if (listaMovimientos.isEmpty() || !nuevaPosicion.equals(listaMovimientos.get(listaMovimientos.size() - 1))) {
                    listaMovimientos.add(nuevaPosicion);
                }

                listaTableroSolucion.add(actual); // Guardar sucesor como parte de la solución
                pasos++;

//                System.out.println("Pasos: " + pasos + ", heurística: " + mejorHeuristica);
//                actual.mostrarTablero();
            }

            if (actual.reyConObjetivo()) {
                solucionado = true;

                String nuevaPosicionFinal = actual.getCoordenada("H");
                if (listaMovimientos.isEmpty() || !nuevaPosicionFinal.equals(listaMovimientos.get(listaMovimientos.size() - 1))) {
                    listaMovimientos.add(nuevaPosicionFinal);
                }
                nuevaPosicionFinal = actual.getCoordenada("R");
                listaMovimientos.add(nuevaPosicionFinal);

                listaTableroSolucion.add(actual);
                nNodos++;
                pasos++;
                break;
            }
        }

//        System.out.print("\nMovimientos realizados por el hueco: ");
//        mostrarMovimientosHueco();
//
//        System.out.println("\nNodos generados: " + nodosGenerados);
//        // System.out.println("Pasos establecidos para intentar llegar al objetivo: " + pasos);

        if (solucionado) {
            System.out.println("\n#### Solución encontrada ####");
            // mostrar estados
            for (int i = 0; i < listaTableroSolucion.size(); i++) {
                System.out.println("Paso: " + (i+1));
                System.out.println("Heurística: " + heuristica(listaTableroSolucion.get(i)));
                listaTableroSolucion.get(i).mostrarTablero();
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