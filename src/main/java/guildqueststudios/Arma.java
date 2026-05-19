package guildqueststudios;

public interface Arma {

    int getDanio();

    String getNombre();

    void usar(Personaje portador,
              Personaje objetivo);

}