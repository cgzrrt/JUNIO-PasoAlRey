package PasoAlRey;

public class EscaladaMaxPendiente {

    // ATRIBUTOS
    private Tablero t;
    private double heuristica;
    private int mejorPosX, mejorPosY;
    private boolean[][] matrizEstados = new boolean[5][5]; // false: no visitado por el rey

    // METODOS
    public EscaladaMaxPendiente(Tablero _t) {
        t = _t;
        heuristica = calcularHeuristica(t.getPosX("R"), t.getPosY("R"));

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (t.getPosX("R") == i && t.getPosY("R") == j) {
                    matrizEstados[i][j] = true;
                }
                else
                    matrizEstados[i][j] = false;
            }
        }
        System.out.println("La heuristica inicial es: " + heuristica);
    }


    // @param Posicion del rey y el hueco
    // @return heuristica
    // calcula la heuristica del metodo
    private double calcularHeuristica(int pReyX, int pReyY) {
        double h;

        // dR0 + DDHR + DOH*0.05

        h = Math.abs( (pReyX - t.getPosX("0")) +  (pReyY - t.getPosY("O")) ) + Math.abs( (t.getPosX("H") - pReyX) + (t.getPosY("H") - pReyY) ) +
                Math.abs( (t.getPosX("O") - t.getPosX("H")) + (t.getPosY("O") - t.getPosY("H")) )*0.5;

//		if ( Math.abs( (pReyX - t.getPosX("O"))  + ( pReyY - t.getPosY("O") ) ) < Math.abs( (t.getPosX("O") - t.getPosX("H")) + (t.getPosY("O") - t.getPosY("H"))) ) {
//			h = Math.abs( (pReyX - t.getPosX("O"))  + ( pReyY - t.getPosY("O") ) );
//		}
//		else {
//			h = Math.abs( (pReyX - t.getPosX("O"))  + ( pReyY - t.getPosY("O") ) ) + Math.abs( (pReyX - t.getPosX("H")) + (pReyY - t.getPosY("H")) );
//		}

        return h;
    }

    // @param posicion x e y de hueco
    // @return distancia d entre hueco y mejor posicion
    private double calcularDistancia(int pHuecoX, int pHuecoY) {
        double d;

        d = Math.abs( ( pHuecoX - mejorPosX) + ( pHuecoY - mejorPosY )  ) ;

        return d;
    }


    // @param posicion x e y
    // @return true si el movimiento es válido, false en caso contrario
    // calcula si el movimiento es posible o no
    private boolean esValido(int x, int y) {
        boolean valido = false;

        if ( x >= 0 && x < 5 && y >= 0 && y < 5 ) {
            if ( !t.getPieza(x, y).trim().equals("M") ) {
                valido = true;
            }
        }
        return valido;
    }

    // calcula el mejor movimiento del rey
    public void movimientoRey() {

        boolean encontrado = false;
        heuristica = calcularHeuristica(t.getPosX("R"), t.getPosY("R"));

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {

                if ( esValido( t.getPosX("R") + i, t.getPosY("R") + j ) ){

                    System.out.println("Calculando posicion: " + (t.getPosX("R") + i) + (t.getPosY("R") + j));

                    if (matrizEstados[t.getPosX("R")+i][t.getPosY("R")+j] == false) {

                        double heurNueva = calcularHeuristica(t.getPosX("R")+i, t.getPosY("R")+j);
                        System.out.println("La heuristica nueva es: " + heurNueva);

                        if (heuristica > heurNueva) {
                            mejorPosX = t.getPosX("R") + i;
                            mejorPosY = t.getPosY("R") + j;

                            heuristica = heurNueva;

                            encontrado = true;
                        }
                    }
                }
            }
        }

        if ( encontrado ) {

            matrizEstados[mejorPosX][mejorPosY] = true;

            System.out.println("El mejor movimiento es: " + mejorPosX + ", " + mejorPosY);

            movimientoHueco();

        }
    }

    // mueve el hueco a la posicion del rey
    public void movimientoHueco() {
        int nIteraciones = 0;
        while (t.getPosX("H") != mejorPosX && t.getPosY("H") != mejorPosY) {


            boolean movido = false;

            for (int i = -1; i < 2; i++) {
                for (int j = -1; j < 2; j++) {
                    double dActual = calcularDistancia(t.getPosX("H"), t.getPosY("H"));
                    // System.out.println("Distancia del hueco al rey en la posicion " + (t.getPosX("H")+i) + ", " + (t.getPosY("H")+j) + ": " + calcularDistancia(t.getPosX("H")+i, t.getPosY("H") + j));

                    if ( esValido( t.getPosX("H"), t.getPosY("H") + j ) &&
                            dActual > calcularDistancia(t.getPosX("H")+i, t.getPosY("H") + j)
                    ) {

                        // System.out.println("Distancia del hueco al rey en la posicion " + (t.getPosX("H")+i) + ", " + (t.getPosY("H")+j) + ": " + calcularDistancia(t.getPosX("H")+i, t.getPosY("H") + j));

                        if (t.moverPieza("H", t.getPosX("H")+i, t.getPosY("H")+j)) {
                            movido = true;
                            break;
                        }
                    }

                    if ( movido ) break;
                }
            }
        }

        // t.moverPieza("H", t.getPosX("R"), t.getPosY("R"));
        t.mostrarTablero();

        System.out.println("");
    }
//
//	private double calcularDistancia(int destinoX, int destinoY, int actualX, int actualY) {
//	    return Math.abs(destinoX - actualX) + Math.abs(destinoY - actualY);
//	}


    public void escMaxPendiente ( ) {

    }

}
