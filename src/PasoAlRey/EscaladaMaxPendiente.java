package PasoAlRey;

import java.util.List;

import Estructuras.*;

public class EscaladaMaxPendiente {
    public void resolver (Tablero inicial) {
        Tablero actual = inicial;
        int pasos = 0;
        int maxPasos = 1000;

        System.out.println("Tablero inicial: ");
        actual.mostrarTablero();

        System.out.println("H inicial: " + heuristica(actual));

        while (!actual.esObjetivo() && pasos < maxPasos && !reyConHueco(actual)) {
            List<Tablero> sucesores = ControlMovimiento.generarSucesores(actual);

            System.out.println("Imprimiendo sucesores: \n");

            for (Tablero s : sucesores) {
                s.mostrarTablero();
                System.out.println("Heuristica: " + heuristica(s));
            }

            System.out.println("\nSucesores impresos\n");

            if (sucesores.isEmpty()) {
                System.out.println("No hay movimientos posibles.");
                break;
            }

            Tablero mejorSucesor = null;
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
                if (!reyConHueco(actual)) {
                    break;
                }
            } else if (!reyConHueco(actual)){
                actual = mejorSucesor;
            }

            pasos++;
            System.out.println("Pasos: " + pasos + ", heuristica: " + mejorHeuristica);
            actual.mostrarTablero();
        }

        if (actual.esObjetivo() || reyConHueco(actual)) {
            System.out.println("Objetivo alcanzado en " + pasos + " pasos");
        } else {
            System.out.println ("No se pudo alcanzar el objetivo");
        }

    }

    private boolean reyConHueco(Tablero t) {
        int [][] direcciones = {
                {-1,0}, {1,0},
                {0,-1}, {0,1},
                {1,-1}, {1,1},
                {-1,1}, {-1,-1}
        };



        boolean juntos = false;

        for (int[] d : direcciones) {
            if ((t.getPosicion("R")[0] + d[0]) == t.getPosicion("O")[0] &&
                    (t.getPosicion("R")[1] + d[1]) == t.getPosicion("O")[1]) {
                juntos = true;
                System.out.println("Rey con hueco");
            }
        }

        return juntos;
    }

    private double heuristica(Tablero t) {
        return (Math.abs (t.getPosicion("R")[0] - t.getPosicion("O")[0]) + Math.abs(t.getPosicion("R")[1] - t.getPosicion("O")[1])) +
                (Math.abs(t.getPosicion("H")[0] - t.getPosicion("O")[0]) + Math.abs(t.getPosicion("H")[1] - t.getPosicion("O")[1])*0.5);
    }

}
