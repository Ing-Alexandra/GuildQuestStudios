package guildqueststudios;

public class HachaVikinga implements Arma {

    @Override
    public int getDanio() {
        return 45;
    }

    @Override
    public String getNombre() {
        return "Hacha Vikinga";
    }

    @Override
    public void usar(Personaje portador,
                     Personaje objetivo) {

        objetivo.recibirDanio(
                getDanio()
        );

    }

}