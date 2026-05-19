package guildqueststudios;

public class FabricaVikingo
implements FabricaEquipamiento{

    public Arma crearArma(){

        return new HachaVikinga();

    }

    public Armadura crearArmadura(){

        return new CueroMetal();

    }

    public String getTematica(){

        return "Vikingo";

    }

    public String getBonus(){

        return "+15 Fuerza";

    }

}