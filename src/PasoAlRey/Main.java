package PasoAlRey;

import java.io.*;

public class Main {

    public static void main(String[] args) {
        Tablero tablero;
        File fichero = new File("PASOALREY1.txt");

        tablero = new Tablero(fichero);

        tablero.mostrarTablero();

        System.out.println( "Escalada máxima pendiente: " );
        EscaladaMaxPendiente emp = new EscaladaMaxPendiente(tablero);

        for (int i = 0; i < 5; i++) {
            emp.movimientoRey();
        }

//		while (tablero.getPosX("R") != tablero.getPosX("O") || tablero.getPosY("R") != tablero.getPosY("O")) {
//
//		}


    }

}
