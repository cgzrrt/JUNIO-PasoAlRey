package PasoAlRey;

import java.util.*;
import Estructuras.Nodo;

/*

 ESTRELLA:

 Guarda en una lista los nodos abiertos que aún no hemos explorado
 En otra guarda los nodos cerrados

 Se guardan ordenados según una función f = h' + g

 Se generan todos los nodos
 Cuando se llega a un nodo solución, se va de padre en padre para sacar el recorrido

*/

public class Estrella {
    // listas que usaremos para guardar información
    List<String> listaMovimientos = new ArrayList<>();
    List<Nodo> listaAbiertos = new LinkedList<>();
    List<Nodo> listaCerrados = new LinkedList<>();
    List<Tablero> listaTablerosSolución = new ArrayList<>();

    // @param tablero dado por el profesor
    // intenta resolver el tablero mediante la búsqueda A*
    public void resolver(Tablero inicial) {
        long horaIni = System.nanoTime();
        int pasos = 0;
        int nNodos = 0;

        Nodo nActual = new Nodo(inicial.getCoordenada("H"), funcionEstrella(inicial,0), inicial);
        nActual.setProfundidad(0);
        int g = 1;

        listaAbiertos.add(nActual);

        while (!nActual.getTablero().reyConObjetivo() && !listaAbiertos.isEmpty()) {
            nActual = listaAbiertos.remove(0); // estamos en el primer nodo de la lista
            listaCerrados.add(nActual); // añadimos el nodo explorado a la lista de cerrados

            List<Tablero> sucesores = ControlMovimiento.generarSucesores(nActual.getTablero()); // genereamos los posibles hijos

//

            // para cada sucesor:
            for (Tablero t : sucesores) {
                boolean estaAbiertos = false;
                boolean estaCerrados = false;

                Nodo rAbierto = encontrarNodo(listaAbiertos, t);
                Nodo rCerrado = encontrarNodo(listaCerrados, t);
                int profundidad = nActual.getProfundidad() + g;
                double fEstrella = funcionEstrella(t,profundidad);

                if(rAbierto != null){
                    if(fEstrella > rAbierto.getProfundidad()){
                        listaAbiertos.remove(rAbierto);
                        Nodo n = new Nodo(t.getCoordenada("H"), fEstrella, t);
                        n.setPadre(nActual);
                        n.setProfundidad(profundidad);
                        listaAbiertos.add(n);

                        estaAbiertos = true;
                    }
                    continue;
                }

                if(rCerrado != null){
                    if(fEstrella < rCerrado.getProfundidad()){  // actualizamos si es mejor tmb en cerrado (viene en lo apuntes)
                        listaCerrados.remove(rCerrado);
                        Nodo n = new Nodo(t.getCoordenada("H"), fEstrella, t);
                        n.setPadre(nActual);
                        n.setProfundidad(profundidad);
                        listaCerrados.add(n);

                        estaCerrados = true;
                    }
                    continue;
                }

                // si no esta en ninguna lista, añadimos el hijo
                Nodo nHijo = new Nodo(t.getCoordenada("H"), fEstrella, t);
                nHijo.setPadre(nActual);
                nHijo.setProfundidad(profundidad);
                listaAbiertos.add(nHijo);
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
            pasos++;
        }

        // hay que ir de padre en padre para sacar los movimientos
        Nodo nodoLista = nActual;

        // movimientos realizados por el hueco para esta solución
        while (nodoLista.getPadre() != null) { // mientras no lleguemos al primer nodo
            listaMovimientos.add(nodoLista.getDato());
            listaTablerosSolución.add(nodoLista.getTablero());
            nodoLista = nodoLista.getPadre();

            pasos++;
        }
        // le damos la vuelta a las listas para mostrarlas en orden
        Collections.reverse(listaMovimientos);
        Collections.reverse(listaTablerosSolución);


        System.out.println("Tablero inicial: \n");
        inicial.mostrarTablero();

        if (solucionado) {
            System.out.println("\n#### Solución encontrada ####\n");
            // mostrar la información
            System.out.println("Estados escogidos para llegar al objetivo:\n");



            for (int i = 0; i < listaTablerosSolución.size(); i++) {
                System.out.println("Paso " + (i+1) + ": ");
                System.out.println("Función f'(n): " + funcionEstrella(listaTablerosSolución.get(i),i));
                listaTablerosSolución.get(i).mostrarTablero();
            }

            System.out.print("\nSecuencia de movimientos: ");
            mostrarMovimientosHueco();
        } else {
            System.out.println("\n#### No se pudo encontrar solución ####");
        }

        System.out.println("\nNodos generados: " + nNodos);

        // tiempo final ejecución
        long horaFin = System.nanoTime();
        System.out.println("Tiempo de ejecución: " + (horaFin-horaIni)/1e6 + " ms");
    }

    private Nodo encontrarNodo(List<Nodo> lista, Tablero t) {
        for (Nodo n : lista) {
            if(tablerosIguales(n.getTablero(), t)) { return n; }
        }
        return null;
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

    private double funcionEstrella (Tablero t, int g) {
        double h = heuristica(t);
        return h + g;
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
    private void mostrarMovimientosHueco () {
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
