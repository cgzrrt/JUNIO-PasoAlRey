package PasoAlRey;

import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n           TÉCNICAS DE RESOLUCIÓN: ");
            System.out.println("1ª Escalada simple");
            System.out.println("2ª Escalada máxima pendiente");
            System.out.println("3ª Escalada simple estocástica");
            System.out.println("4ª Primero mejor");
            System.out.println("5ª Estrella (A*)");

            System.out.println("\n[0] Terminar programa");
            System.out.println("[1 al 10] Elegir Tablero: ");

            Tablero tablero = null;
            ElegirTablero elegirTablero = new ElegirTablero();
            File fichero = elegirTablero.elegirUno();

            if (fichero == null) {
                System.out.println("Terminando el programa.");
                System.exit(0); // Termina el programa correctamente
            }

            if(fichero.exists()) {
                tablero = new Tablero(fichero);
            }


                        //1

            System.out.println("\n-------------------------");
            System.out.println("---- ESCALADA SIMPLE ----");
            System.out.println("-------------------------");
                        Escalada esc = new Escalada();
                        esc.resolver(tablero);

                        System.out.println("");

                        //2

            System.out.println("\n-----------------------------------");
            System.out.println("---- ESCALADA MÁXIMA PENDIENTE ----");
            System.out.println("-----------------------------------");
                        EscaladaMaxPendiente escMP = new EscaladaMaxPendiente();
                        escMP.resolver(tablero);

                        System.out.println("");

                        //3

            System.out.println("\n------------------------------");
            System.out.println("---- ESCALADA ESTOCÁSTICA ----");
            System.out.println("------------------------------");
                        System.out.println("\n ALFA = 1.0" );
                        EscaladaEstocastica escEst = new EscaladaEstocastica();
                        escEst.resolver(tablero);

                        System.out.println("");

                        //4

            System.out.println("\n-----------------------");
            System.out.println("---- PRIMERO MEJOR ----");
            System.out.println("-----------------------");
                        PrimeroMejor pMejor = new PrimeroMejor();
                        pMejor.resolver(tablero);

                        System.out.println("");

                        //5

            System.out.println("\n-----------------------");
            System.out.println("---- ESTRELLA (A*) ----");
            System.out.println("-----------------------");
                        Estrella estr = new Estrella();
                        estr.resolver(tablero);

            System.out.println("\n#################################################");




        }
    }

}
