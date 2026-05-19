package guildqueststudios;

public class FabricaDemoniaca
implements FabricaEquipamiento{

    public Arma crearArma(){

        return new EspadaDemoniaca();

    }

    public Armadura crearArmadura(){

        return new EscamasDragon();

    }

    public String getTematica(){

        return "Demoniaco";

    }

    public String getBonus(){

        return "+25 Magia";

    }

}