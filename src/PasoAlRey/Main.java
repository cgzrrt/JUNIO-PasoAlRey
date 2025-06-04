package PasoAlRey;

import java.io.*;

public class Main {

    public static void main(String[] args) {
        Tablero tablero;
        File fichero = new File("PASOALREY2.txt"); // NOTA: los tableros 3 y 5 no tienen solución

        tablero = new Tablero(fichero);

        System.out.println("---- ESCALADA SIMPLE ---- ");
        Escalada esc = new Escalada();
        esc.resolver(tablero);

        System.out.println("");

        System.out.println( "\n\n---- ESCALADA MAX PENDIENTE ----" );
        EscaladaMaxPendiente escMP = new EscaladaMaxPendiente();
        escMP.resolver(tablero);

        System.out.println("");

        System.out.println("\n\n---- ESCALADA SIMPLE ESTOCÁSTICA---- ");
        Escalada escEst = new Escalada();
        escEst.resolver(tablero);

        System.out.println("");

        System.out.println("\n\n---- PRIMERO MEJOR ----");
        PrimeroMejor pMejor = new PrimeroMejor();
        pMejor.resolver(tablero);

        System.out.println("");

        System.out.println("\n\n---- ESTRELLA (A*) ----");
        Estrella estr = new Estrella();
        estr.resolver(tablero);
    }

}
