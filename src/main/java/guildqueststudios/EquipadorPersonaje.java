package guildqueststudios;

public class EquipadorPersonaje {

    public static int equipar(
            Personaje personaje,
            FabricaEquipamiento fabrica
    ){

        Arma arma=
                fabrica.crearArma();

        Armadura armadura=
                fabrica.crearArmadura();

        int bonus=0;

        if(
           fabrica instanceof
                   FabricaVikingo
        ){

            bonus=15;

        }

        else if(
                fabrica instanceof
                        FabricaElfica
        ){

            bonus=20;

        }

        else{

            bonus=25;

        }



        int atributo=0;
        String nombreAtributo="";


        if(
                personaje
                instanceof Guerrero
        ){

            atributo=
              ((Guerrero)
               personaje)
               .getFuerza();

            nombreAtributo=
                    "Fuerza";

        }



        if(
                personaje
                instanceof Mago
        ){

            atributo=
             ((Mago)
              personaje)
              .getMana();

            nombreAtributo=
                    "Mana";

        }



        if(
                personaje
                instanceof Arquero
        ){

            atributo=
             ((Arquero)
              personaje)
              .getPunteria();

            nombreAtributo=
                    "Punteria";

        }



        int nuevo=
                atributo+
                bonus;


        int total=
                nuevo+
                arma.getDanio();



        System.out.println(

                "\n--- EQUIPAMIENTO OBTENIDO ---"

        );


        System.out.println(

                "Arma: "

                +arma.getNombre()

                +" (Daño: "

                +arma.getDanio()

                +")"

        );



        System.out.println(

                "Armadura: "

                +armadura.getNombre()

                +" (Defensa: "

                +armadura.getDefensa()

                +")"

        );



        System.out.println(

                "\n--- "

                +personaje.getNombre()

                +" EQUIPADO ---"

        );



        System.out.println(

                nombreAtributo+

                ": "

                +atributo+

                " + "

                +bonus+

                " = "

                +nuevo

        );



        System.out.println(

                "Daño ataque: "

                +arma.getDanio()

                +" + "

                +nuevo

                +" = "

                +total

        );


        return total;

    }

}