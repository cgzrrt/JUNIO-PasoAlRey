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
        int nodosGenerados = 0;
        int maxPasos = 1000;
        boolean solucionado = false;

        System.out.println("Tablero inicial: ");
        actual.mostrarTablero();
        listaTableroSolucion.add(actual);  // Guardar estado inicial

        System.out.println("H inicial: " + heuristica(actual));

        while (pasos < maxPasos && !actual.reyConHueco()) {
            List<Tablero> sucesores = ControlMovimiento.generarSucesores(actual);

            if (sucesores.isEmpty()) {
                System.out.println("No hay movimientos posibles.");
                break;
            }

            Tablero mejorSucesor = null;
            double heurActual = heuristica(actual);
            double mejorHeuristica = heuristica(actual);

            for (Tablero t : sucesores) {
                double h = heuristica(t);
                if (h < mejorHeuristica) {
                    mejorHeuristica = h;
                    mejorSucesor = t;
                }
            }

            nodosGenerados++;

            if (mejorSucesor == null) {
                System.out.println("No se encontró mejor sucesor");
                if (!actual.reyConHueco()) {
                    break;
                }
            }
            else {
                actual = mejorSucesor;

                // Agregar posición del hueco solo si no es igual a la última registrada
                String nuevaPosicion = actual.getPosicionHueco();
                if (listaMovimientos.isEmpty() || !nuevaPosicion.equals(listaMovimientos.get(listaMovimientos.size() - 1))) {
                    listaMovimientos.add(nuevaPosicion);
                }

                listaTableroSolucion.add(actual); // Guardar sucesor como parte de la solución
                pasos++;

                System.out.println("Pasos: " + pasos + ", heurística: " + mejorHeuristica);
                actual.mostrarTablero();
            }

            if (actual.reyConHueco()) {
                solucionado = true;

                String nuevaPosicionFinal = actual.getPosicionHueco();
                if (listaMovimientos.isEmpty() || !nuevaPosicionFinal.equals(listaMovimientos.get(listaMovimientos.size() - 1))) {
                    listaMovimientos.add(nuevaPosicionFinal);
                }

                listaTableroSolucion.add(actual);
                pasos++;
                break;
            }
        }

        System.out.print("\nMovimientos realizados por el hueco: ");
        mostrarMovimientosHueco();

        System.out.println("\nNodos generados: " + nodosGenerados);
        System.out.println("Pasos establecidos para intentar llegar al objetivo: " + pasos);

        if (solucionado) {
            System.out.println("\n####Solución encontrada####");
        }
        else{
            System.out.println("\n####No se pudo encontrar solución####");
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
        return (Math.abs (t.getPosicion("R")[0] - t.getPosicion("O")[0]) + Math.abs(t.getPosicion("R")[1] - t.getPosicion("O")[1])) +
                (Math.abs(t.getPosicion("H")[0] - t.getPosicion("O")[0]) + Math.abs(t.getPosicion("H")[1] - t.getPosicion("O")[1])*0.5);
    }

}