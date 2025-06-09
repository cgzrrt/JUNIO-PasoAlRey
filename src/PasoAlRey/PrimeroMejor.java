package PasoAlRey;

import java.util.*;
import Estructuras.Nodo;

/*

PRIMERO MEJOR:

 Guarda en una lista los nodos abiertos que aún no hemos explorado
 En otra guarda los nodos cerrados

 Los guarda ordenados por heurística (menor-mayor)

 SE GENERAN TODOS LOS NODOS
 CUANDO LLEGO AL NODO SOLUCION VOY DE PADRE EN PADRE PARA SACAR EL RECORRIDO

*/

public class PrimeroMejor {
    // listas que usaremos para guardar información
    List<String> listaMovimientos = new ArrayList<>();
    List<Nodo> listaAbiertos = new LinkedList<>();
    List<Nodo> listaCerrados = new LinkedList<>();
    List<Tablero> listaTablerosSolución = new ArrayList<>();

    // @param tablero dado por el profesor
    // intenta resolver el tablero mediante la búsqueda de primero mejor
    public void resolver(Tablero inicial) {
        long horaIni = System.nanoTime();
        // int pasos = 0;
        int nNodos = 0;
        Nodo nActual = new Nodo(inicial.getCoordenada("H"), heuristica(inicial), inicial);

        listaAbiertos.add(nActual);

        while (!nActual.getTablero().reyConObjetivo() && !listaAbiertos.isEmpty()) {
            nActual = listaAbiertos.remove(0); // estamos en el primer nodo de la lista
            // añadimos a la lista de cerrados
            listaCerrados.add(nActual);

            List<Tablero> sucesores = ControlMovimiento.generarSucesores(nActual.getTablero()); // genereamos los posibles hijos

            // para cada sucesor:
            for (Tablero t : sucesores) {
                boolean estaAbiertos = false;
                boolean estaCerrados = false;

                // comprobamos si esta en la lista abiertos
                for (int i = 0; i < listaAbiertos.size(); i++) {
                    if (tablerosIguales(listaAbiertos.get(i).getTablero(), t)) {
                        estaAbiertos = true;
                    }
                }

                // comprobamos si esta en la lista cerrados
                for (int j = 0; j < listaCerrados.size(); j++) {
                    if (tablerosIguales(listaCerrados.get(j).getTablero(), t)) {
                        estaCerrados = true;
                    }
                }

                // si no esta en ninguna lista, añadimos el hijo
                if (!estaAbiertos && !estaCerrados) {
                    Nodo nHijo = new Nodo(t.getCoordenada("H"), heuristica(t), t);
                    nHijo.setPadre(nActual);
                    listaAbiertos.add(nHijo);
                }
                nNodos++;
            }

            // una vez añadimos los hijos, ordenamos la lista por heuristica
            ordenarLista(listaAbiertos);
        }

        boolean solucionado = false;

        // comprobamos estado del tablero tras el bucle
        if (nActual.getTablero().reyConObjetivo()) {
            solucionado = true;
            Tablero tFinal = ControlMovimiento.cambiarReyYObjetivo(nActual.getTablero());
            listaMovimientos.add(nActual.getTablero().getCoordenada("R"));
            listaTablerosSolución.add(tFinal);
            // pasos++;
        }

        // hay que ir de padre en padre para sacar los movimientos
        Nodo nodoLista = nActual;

        // movimientos realizados por el hueco para esta solución
        while (nodoLista.getPadre() != null) { // mientras no lleguemos al primer nodo
            listaTablerosSolución.add(nodoLista.getTablero());
            listaMovimientos.add(nodoLista.getDato());
            nodoLista = nodoLista.getPadre();

            // pasos++;
        }
        // le damos la vuelta a las listas para mostrarlas en orden
        Collections.reverse(listaMovimientos);
        Collections.reverse(listaTablerosSolución);

        // System.out.println("Pasos establecidos para intentar llegar al objetivo: " + pasos);
        System.out.print("Tablero inicial: \n");
        inicial.mostrarTablero();

        if (solucionado) {
            System.out.println("\n#### Solución encontrada ####\n");

            // mostrar la información
            System.out.println("\nEstados escogidos para llegar al objetivo:\n");

            for (int i = 0; i < listaTablerosSolución.size(); i++) {
                System.out.println("Paso " + (i+1) + ": ");
                System.out.println("Heurística: " + heuristica(listaTablerosSolución.get(i)));
                listaTablerosSolución.get(i).mostrarTablero();
            }
            // mostrar lista movimientos
            System.out.print("\nSecuencia de movimientos: ");
            mostrarMovimientos();
        } else {
            System.out.println("\n####No se pudo encontrar solución####");
        }
        System.out.println("\nNodos generados: " + nNodos);

        // tiempo final ejecución
        long horaFin = System.nanoTime();
        System.out.println("Tiempo de ejecución: " + (horaFin-horaIni)/1e6 + " ms");
    }

    // @param tableros a comparar
    // @return true si son iguales, false en caso contrario
    private boolean tablerosIguales(Tablero t1, Tablero t2) {
        String[][] m1 = t1.getMatriz();
        String[][] m2 = t2.getMatriz();
        boolean esIgual = true;
        for (int i = 0; i < t1.getTamano(); i++) {
            for (int j = 0; j < t1.getTamano(); j++) {
                if (!m1[i][j].trim().equals(m2[i][j].trim())) {
                    esIgual = false;
                }
            }
        }
        return esIgual;
    }

    // @param tablero
    // @return heuristica del estado
    // calcula la distancia entre el rey y el objetivo, el rey y el hueco, y en menor medida, entre el objetivo y el hueco
    private double heuristica(Tablero t) {
        return (Math.abs (t.getPosicion("R")[0] - t.getPosicion("O")[0]) + Math.abs(t.getPosicion("R")[1] - t.getPosicion("O")[1])) +
                (Math.abs (t.getPosicion("R")[0] - t.getPosicion("H")[0]) + Math.abs(t.getPosicion("R")[1] - t.getPosicion("H")[1])) +
                (Math.abs (t.getPosicion("O")[0] - t.getPosicion("H")[0]) + Math.abs(t.getPosicion("O")[1] - t.getPosicion("H")[1]))*0.5;
    }

    // muestra los movimientos realizados por el hueco
    private void mostrarMovimientos () {
        for (int i = 0; i < listaMovimientos.size(); i++) {
            System.out.print(listaMovimientos.get(i));
            if (i != listaMovimientos.size()-1) {
                System.out.print(", ");
            }
        }
    }

    // @param lista de nodos
    // ordena la lista de menor a mayor según la heurística de sus nodos
    private void ordenarLista(List<Nodo> lista) {
        Collections.sort(lista, new Comparator<Nodo>() {
            public int compare(Nodo n1, Nodo n2) {
                if (n1.getHeuristica() < n2.getHeuristica()) {
                    return -1;
                }
                else {
                    return 1;
                }
            }
        });
    }
}
