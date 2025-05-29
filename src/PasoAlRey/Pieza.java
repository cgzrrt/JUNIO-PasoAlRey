package PasoAlRey;

public class Pieza {
    // ATRIBUTOS
    private int[] pos;
    private String tipo;


    // METODOS
    public Pieza (String _tipo, int _posX, int _posY) {
        tipo = _tipo;
        pos = new int[2];
        pos[0] = _posX;
        pos[1] = _posY;
    }

    // @return posicion X de la pieza
    public int[] getPosicion() {
        return pos;
    }

    // @param posiciones X e Y de la pieza
    // actualiza las coordenadas de la pieza
    public void setPosicion (int x, int y) {
        pos[0] = x;
        pos[1] = y;
    }
}
