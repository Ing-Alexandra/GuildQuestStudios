package guildqueststudios;

import java.util.Scanner;

public class JuegoDemo {

    public static void main(
            String[] args
    ){

        Scanner sc=
                new Scanner(
                        System.in
                );


        System.out.println(

                "=== GUILD QUEST STUDIOS ==="

        );



        Personaje jugador=

                MenuJugador
                .crearPersonaje();



        System.out.println(

                "\n--- PERSONAJE CREADO ---"

        );


        jugador.mostrarInfo();



        System.out.println(

                "\nSelecciona equipamiento"

        );


        System.out.println(
                "1 Vikingo"
        );


        System.out.println(
                "2 Elfico"
        );


        System.out.println(
                "3 Demoniaco"
        );


        int op=
                sc.nextInt();



        FabricaEquipamiento
                fabrica=
                null;



        switch(op){

            case 1:

                fabrica=
                 new FabricaVikingo();

                break;


            case 2:

                fabrica=
                 new FabricaElfica();

                break;



            case 3:

                fabrica=
                 new FabricaDemoniaca();

        }



        int danioFinal=

                EquipadorPersonaje
                .equipar(

                        jugador,

                        fabrica

                );



        System.out.println(

                "\n¡COMBATE!"

        );



        Personaje goblin=

                new Guerrero(
                        "Goblin"
                );



        goblin.recibirDanio(
                danioFinal
        );



        System.out.println(

                jugador.getNombre()

                +" ataca al Goblin"

        );



        System.out.println(

                "Goblin recibe "

                +danioFinal

                +" de daño"

        );



        if(

                goblin.getVida()
                        <=0

        ){

            System.out.println(

                    "Goblin derrotado"

            );

        }


        else{

            System.out.println(

                    "Vida restante goblin: "

                    +goblin.getVida()

            );

        }


    }

}