package guildqueststudios;

public class ArcoElfico implements Arma {

    public int getDanio() {

        return 35;

    }

    public String getNombre() {

        return "Arco Elfico";

    }

    public void usar(Personaje portador,
                     Personaje objetivo) {

        objetivo.recibirDanio(
                getDanio()
        );

    }

}