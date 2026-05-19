package guildqueststudios;

public interface Personaje {

    String getNombre();

    int getNivel();

    int getVida();

    String getClasePersonaje();

    void recibirDanio(int danio);

    void atacar(Personaje objetivo);

    void subirNivel();

    void mostrarInfo();

}