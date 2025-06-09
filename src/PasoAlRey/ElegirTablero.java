package PasoAlRey;

import java.io.File;
import java.util.Scanner;

public class ElegirTablero{

    ElegirTablero(){
    }

    File elegirUno() {
        File fichero = null;
        boolean opcion = false;

        while(!opcion) {
            int t;
            Scanner sc = new Scanner(System.in);

            t = sc.nextInt();

            switch (t) {
                case 0:
                    opcion = true;
                    break;
                case 1:
                    fichero = new File("PASOALREY1.txt");
                    opcion = true;
                    break;

                case 2:
                    fichero = new File("PASOALREY2.txt");
                    opcion = true;
                    break;

                case 3:
                    fichero = new File("PASOALREY3.txt");
                    opcion = true;
                    break;

                case 4:
                    fichero = new File("PASOALREY4.txt");
                    opcion = true;
                    break;

                case 5:
                    fichero = new File("PASOALREY5.txt");
                    opcion = true;
                    break;

                case 6:
                    fichero = new File("PASOALREY6.txt");
                    opcion = true;
                    break;

                case 7:
                    fichero = new File("PASOALREY7.txt");
                    opcion = true;
                    break;

                case 8:
                    fichero = new File("PASOALREY8.txt");
                    opcion = true;
                    break;

                case 9:
                    fichero = new File("PASOALREY9.txt");
                    opcion = true;
                    break;

                case 10:
                    fichero = new File("PASOALREY10.txt");
                    opcion = true;
                    break;

                default:
                    System.out.println("No existe el tablero seleccionado, elige una opcion del 1 al 10: ");
            }
        }

        return fichero;
    }
}
