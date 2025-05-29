package PasoAlRey;

import java.io.*;
import java.util.*;

public class Tablero {
    // ATRIBUTOS
    private String[][] matriz = new String[5][5];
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

    // muestra el tablero en pantalla
    public void mostrarTablero() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.print("\n");
        }
    }

    // inicializa el tablero y crea los objetos rey, hueco y objetivo
    private void inicializar() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {

                String dato = matriz[i][j].trim();
                switch (dato) {
                    case "R":
                        System.out.println("Rey creado");
                        rey = new Pieza("R", i, j);
                        break;
                    case "H":
                        System.out.println("Hueco creado");
                        hueco = new Pieza("H", i, j);
                        break;
                    case "O":
                        System.out.print("Objetivo creado");
                        objetivo = new Pieza("O", i, j);
                        break;
                }

            }
        }
        System.out.println("");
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
    public int getPosX(String pieza) {
        int x = 0;

        switch (pieza) {
            case "R":
                x = rey.getPosX();
                break;
            case "H":
                x = hueco.getPosX();
                break;
            case "O":
                x = objetivo.getPosX();
                break;
        }

        return x;
    }

    // @param pieza
    // @return posicion y de la pieza indicada
    public int getPosY(String pieza) {
        int y = 0;

        switch (pieza) {
            case "R":
                y = rey.getPosY();
                break;
            case "H":
                y = hueco.getPosY();
                break;
            case "O":
                y = objetivo.getPosY();
                break;
        }
        return y;
    }

    // @param pieza y nuevas posiciones
    // mueve la pieza a las nuevas posiciones
    public boolean moverPieza(String pieza, int nuevaX, int nuevaY) {
        boolean mover = false;

        if ( pieza == "H" ) {
            switch (getPieza(nuevaX, nuevaY)) {

                case "A":
                    if ( hueco.getPosX() != nuevaX && hueco.getPosY() != nuevaY) {
                        setPieza("A", hueco.getPosX(), hueco.getPosY());
                        setPieza("H", nuevaX, nuevaY);

                        hueco.setPosicion(nuevaX, nuevaY);

                        mover = true;
                    }
                    break;
                case "T":
                    if (hueco.getPosX() == nuevaX || hueco.getPosY() == nuevaY) {
                        setPieza("T", hueco.getPosX(), hueco.getPosY());
                        setPieza("H", nuevaX, nuevaY);

                        hueco.setPosicion(nuevaX, nuevaY);

                        mover = true;
                    }
                    break;
                case "R":
                    setPieza("R", hueco.getPosX(), hueco.getPosY());

                    mostrarTablero();

                    setPieza("H", rey.getPosX(), rey.getPosY());

                    mostrarTablero();

                    rey.setPosicion(hueco.getPosX(), hueco.getPosY());
                    hueco.setPosicion(nuevaX, nuevaY);

                    System.out.println("Posicion nueva del hueco: " + hueco.getPosX() + ", " + hueco.getPosY());
                    System.out.println("Posicion nueva del rey: " + rey.getPosX() + ", " + rey.getPosY());

                    mover = true;

                    break;
            }
        }

        return mover;
    }

}
