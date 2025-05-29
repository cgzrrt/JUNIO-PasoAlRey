package PasoAlRey;

import java.io.*;

public class Main {

    public static void main(String[] args) {
        Tablero tablero;
        File fichero = new File("PASOALREY2.txt");

        tablero = new Tablero(fichero);

        tablero.mostrarTablero();

        System.out.println( "\n\n---- ESCALADA MAX PENDIENTE ----" );

        EscaladaMaxPendiente escMP = new EscaladaMaxPendiente();
        escMP.resolver(tablero);

        System.out.println("");

        System.out.println("\n\n---- ESCALADA SIMPLE ---- ");

        Escalada esc = new Escalada();

        esc.resolver(tablero);

    }

}
