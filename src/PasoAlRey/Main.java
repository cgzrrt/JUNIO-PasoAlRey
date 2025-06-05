package PasoAlRey;

import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Tablero tablero = null;
        ElegirTablero elegirTablero = new ElegirTablero();
        File fichero = elegirTablero.elegirUno();

        if(fichero.exists()) {
            tablero = new Tablero(fichero);
        }

        Scanner sc = new Scanner(System.in);
        String opcion;

        System.out.println("\n           TÉCNICAS DE RESOLUCIÓN: ");
        System.out.println("[1] Escalada simple");
        System.out.println("[2] Escalada máxima pendiente");
        System.out.println("[3] Escalada simple estocástica");
        System.out.println("[4] Primero mejor");
        System.out.println("[5] Estrella (A*)");
        System.out.println("[0] Terminar programa");


        while (true) {
            System.out.print("\nIngresa una opcion: ");
            opcion = sc.nextLine().trim().toUpperCase();

            switch (opcion) {
                case "1":
                    System.out.println("\n\n---- ESCALADA SIMPLE ---- ");
                    Escalada esc = new Escalada();
                    esc.resolver(tablero);

                    System.out.println("");
                break;

                case "2":
                    System.out.println("\n\n---- ESCALADA MAX PENDIENTE ----");
                    EscaladaMaxPendiente escMP = new EscaladaMaxPendiente();
                    escMP.resolver(tablero);

                    System.out.println("");
                break;

                case "3":
                    System.out.println("\n\n---- ESCALADA SIMPLE ESTOCÁSTICA---- ");
                    System.out.println("\n ALFA = 1.0" );
                    EscaladaEstocastica escEst = new EscaladaEstocastica();
                    escEst.resolver(tablero);

                    System.out.println("");
                break;

                case "4":
                    System.out.println("\n\n---- PRIMERO MEJOR ----");
                    PrimeroMejor pMejor = new PrimeroMejor();
                    pMejor.resolver(tablero);

                    System.out.println("");
                break;

                case "5":
                    System.out.println("\n\n---- ESTRELLA (A*) ----");
                    Estrella estr = new Estrella();
                    estr.resolver(tablero);

                    System.out.println("");
                break;

                case "0":
                    System.out.println("Programa terminado.");
                    return;

                default:
                    System.out.println("Opción no valida");

            }
        }
    }

}
