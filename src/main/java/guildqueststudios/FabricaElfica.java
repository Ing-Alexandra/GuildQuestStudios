package guildqueststudios;

public class FabricaElfica
implements FabricaEquipamiento{

    public Arma crearArma(){

        return new ArcoElfico();

    }

    public Armadura crearArmadura(){

        return new TunicaHojas();

    }

    public String getTematica(){

        return "Elfico";

    }

    public String getBonus(){

        return "+20 Punteria";

    }

}