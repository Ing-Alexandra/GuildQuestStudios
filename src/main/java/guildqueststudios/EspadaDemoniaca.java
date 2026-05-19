package guildqueststudios;

public class EspadaDemoniaca
implements Arma{

    public int getDanio(){

        return 55;

    }

    public String getNombre(){

        return "Espada Demoniaca";

    }

    public void usar(
            Personaje portador,
            Personaje objetivo
    ){

        objetivo.recibirDanio(
                getDanio()
        );

    }

}