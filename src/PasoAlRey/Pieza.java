package PasoAlRey;

public class Pieza {
    // ATRIBUTOS
    private int posX;
    private int posY;
    private String tipo;


    // METODOS
    public Pieza (String _tipo, int _posX, int _posY) {
        tipo = _tipo;
        posX = _posX;
        posY = _posY;
    }

    // @return posicion X de la pieza
    public int getPosX() {
        return posX;
    }

    // @return posicion Y de la pieza
    public int getPosY() {
        return posY;
    }

    // @param posiciones X e Y de la pieza
    // actualiza las coordenadas de la pieza
    public void setPosicion (int x, int y) {
        posX = x;
        posY = y;
    }
}
