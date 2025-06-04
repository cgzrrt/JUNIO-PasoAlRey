package PasoAlRey;

import java.io.File;
import java.util.Scanner;

public class ElegirTablero{

    ElegirTablero(){
    }

    File elegirUno() {
        System.out.println("Elegir Tablero (del 1 al 10): ");
        File fichero = null;

        int t;
        Scanner sc = new Scanner(System.in);

        t = sc.nextInt();

        switch (t) {
            case 1:
                fichero = new File("PASOALREY1.txt"); // NOTA: los tableros 3 y 5 no tienen solución
                break;

            case 2:
                fichero = new File("PASOALREY2.txt");
                break;

            case 3:
                fichero = new File("PASOALREY3.txt");
                break;

            case 4:
                fichero = new File("PASOALREY4.txt");
                break;

            case 5:
                fichero = new File("PASOALREY5.txt");
                break;

            case 6:
                fichero = new File("PASOALREY6.txt");
                break;

                case 7:
                    fichero = new File("PASOALREY7.txt");
                    break;

            case 8:
                fichero = new File("PASOALREY8.txt");
                break;

            case 9:
                fichero = new File("PASOALREY9.txt");
                break;

            case 10:
                fichero = new File("PASOALREY10.txt");
                break;

            default:
                System.out.println("No existe el tablero seleccionado, elige una opcion del 1 al 10: ");
        }

        return fichero;
    }
}
