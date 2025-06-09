package PasoAlRey;

import java.io.*;
import java.util.*;

public class Tablero {
    // ATRIBUTOS
    private int tam = 5;
    private String[][] matriz = new String[tam][tam];
    private Pieza rey;
    private Pieza hueco;
    private Pieza objetivo;


    // METODOS

    // @param fichero txt
    // crea el tablero en base al fichero creado
    public Tablero (File tablero) {
        // leemos el fichero y guardamos los datos en la matriz
        try {
            Scanner scanner = new Scanner(tablero);
            int i = 0;
            String[] info;
            String dato;

            while (scanner.hasNextLine()) {
                dato = scanner.nextLine();
                info = dato.split(",");

                for (int j=0; j<matriz.length; j++) {
                    matriz[i][j] = info[j];
                }
                i++;
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("El archivo no existe");
            throw new RuntimeException(e);
        }

        inicializar();
    }

    // usado para crear tableros hijos
    public Tablero (Tablero t) {
        tam = t.matriz.length;
        this.matriz = new String[tam][tam];

        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                this.matriz[i][j] = t.matriz[i][j];
            }
        }

        inicializar();
    }

    // muestra el tablero en pantalla
    public void mostrarTablero() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.print("\n");
        }

        System.out.println("");
    }

    // inicializa el tablero y crea los objetos rey, hueco y objetivo
    public void inicializar() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {

                String dato = matriz[i][j].trim();
                switch (dato) {
                    case "R":
                        rey = new Pieza("R", i, j);
                        break;
                    case "H":
                        hueco = new Pieza("H", i, j);
                        break;
                    case "O":
                    case "X":
                        objetivo = new Pieza("O", i, j);
                        break;
                }

            }
        }
    }


    public boolean reyConObjetivo() {
        int [][] direcciones = {
                {-1,0}, {1,0},
                {0,-1}, {0,1},
                {1,-1}, {1,1},
                {-1,1}, {-1,-1}
        };

        boolean juntos = false;

        for (int[] d : direcciones) {
            if ((getPosicion("R")[0] + d[0]) == getPosicion("O")[0] &&
                    (getPosicion("R")[1] + d[1]) == getPosicion("O")[1]) {
                juntos = true;
            }
        }

        return juntos;
    }

    public boolean esObjetivo() {
        return getPosicion("R")[0] == getPosicion("O")[0] && getPosicion("R")[1] == getPosicion("O")[1];
    }

    public String getCoordenada(String pieza) {

        char posF = ' ';
        char posC = ' ';

        switch (getPosicion(pieza)[0]) {
            case 0:
                posF = 'a';
                break;
            case 1:
                posF = 'b';
                break;
            case 2:
                posF = 'c';
                break;
            case 3:
                posF = 'd';
                break;
            case 4:
                posF = 'e';
                break;
        }

        switch (getPosicion(pieza)[1]) {
            case 0:
                posC = '1';
                break;
            case 1:
                posC = '2';
                break;
            case 2:
                posC = '3';
                break;
            case 3:
                posC = '4';
                break;
            case 4:
                posC = '5';
                break;
        }

        String posPieza= Character.toString(posF) + Character.toString(posC);

        return posPieza;
    }

    public String getPosicionHueco() {

        char posF = ' ';
        char posC = ' ';

        switch (getPosicion("H")[0]) {
            case 0:
                posF = 'a';
                break;
            case 1:
                posF = 'b';
                break;
            case 2:
                posF = 'c';
                break;
            case 3:
                posF = 'd';
                break;
            case 4:
                posF = 'e';
                break;
        }

        switch (getPosicion("H")[1]) {
            case 0:
                posC = '1';
                break;
            case 1:
                posC = '2';
                break;
            case 2:
                posC = '3';
                break;
            case 3:
                posC = '4';
                break;
            case 4:
                posC = '5';
                break;
        }

        String posHueco = Character.toString(posF) + Character.toString(posC);

        return posHueco;
    }

    // @param posicion de la pieza
    // @return pieza de la posicion indicada
    public String getPieza(int x, int y) {
        return matriz[x][y];
    }

    // @param posicion de la pieza y pieza a poner
    public void setPieza(String pieza, int x, int y) {
        matriz[x][y] = pieza;
    }

    // @param pieza
    // @return posicion x de la pieza indicada
    public int[] getPosicion(String pieza) {
        int[] p = {0, 0};

        switch (pieza) {
            case "R":
                p = rey.getPosicion();
                break;
            case "H":
                p = hueco.getPosicion();
                break;
            case "O":
            //case "X":
                p = objetivo.getPosicion();
                break;
        }

        return p;
    }

    public String[][] getMatriz() {
        return matriz;
    }

    public int getTamano () {
        return tam;
    }


}
