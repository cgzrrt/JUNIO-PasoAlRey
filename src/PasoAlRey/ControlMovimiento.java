package PasoAlRey;

import java.util.*;

public class ControlMovimiento {


    public static List<Tablero> generarSucesores (Tablero actual) {
        List<Tablero> sucesores = new ArrayList<>();
        int[] posHueco = actual.getPosicion("H");

        int [][] direcciones = {
                {-1,0}, {1,0},
                {0,-1}, {0,1},
                {1,-1}, {1,1},
                {-1,1}, {-1,-1}
        };

        for (int[] d : direcciones) {
            int nfila = posHueco[0] + d[0];
            int ncol = posHueco[1] + d[1];

            if (esValido(nfila, ncol, actual)) {
                String pieza = actual.getPieza(nfila, ncol).trim();

                if (esMovimientoValido(pieza, nfila, ncol, posHueco[0], posHueco[1])) {
                    Tablero nuevo = new Tablero(actual);

                    String piezaCambiada = nuevo.getPieza(nfila, ncol);
                    String huecoActual = nuevo.getPieza(posHueco[0], posHueco[1]);

                    // intercambiamos
                    nuevo.setPieza(piezaCambiada, posHueco[0], posHueco[1]);
                    nuevo.setPieza(huecoActual, nfila, ncol);

                    nuevo.inicializar();

                    sucesores.add(nuevo);
                }
            }
        }

        return sucesores;
    }

    public static Tablero cambiarReyYObjetivo(Tablero actual) {
        Tablero nuevo = new Tablero(actual);

        int[] posRey = new int[2];

        posRey[0] = nuevo.getPosicion("R")[0];
        posRey[1] = nuevo.getPosicion("R")[1];


        nuevo.setPieza("R", nuevo.getPosicion("O")[0], nuevo.getPosicion("O")[1]);
        nuevo.setPieza("X", posRey[0], posRey[1]);

        nuevo.inicializar();

        return nuevo;
    }

    private static boolean esValido(int x, int y, Tablero t) {
        boolean valido = false;

        if ( x >= 0 && x < 5 && y >= 0 && y < 5 ) {
            if ( !t.getPieza(x, y).trim().equals("M") ) {
                valido = true;
            }
        }
        return valido;
    }

    private static boolean esMovimientoValido(String tipo, int px, int py, int hx, int hy) {
        int dx = Math.abs(px - hx);
        int dy = Math.abs(py - hy);

        switch (tipo) {
            case "R": // Rey: una casilla en cualquier dirección
                return dx <= 1 && dy <= 1 && (dx + dy != 0);
            case "T": // Torre: solo en línea recta, cualquier distancia
                return (dx == 0 || dy == 0);
            case "A": // Alfil: diagonal, cualquier distancia
                return dx == dy;
            default:
                return false;
        }
    }


}
