package guildqueststudios;

import java.util.Scanner;

public class MenuJugador {

    static Scanner sc=
            new Scanner(
                    System.in
            );

    public static Personaje
    crearPersonaje(){

        System.out.println(
                "1 Guerrero"
        );

        System.out.println(
                "2 Mago"
        );

        System.out.println(
                "3 Arquero"
        );

        int op=
                sc.nextInt();

        sc.nextLine();

        System.out.println(
                "Nombre:"
        );

        String nombre=
                sc.nextLine();

        FabricaPersonajes f=
                null;


        switch(op){

            case 1:

                f=
                 new FabricaGuerrero();

                break;


            case 2:

                f=
                 new FabricaMago();

                break;


            case 3:

                f=
                 new FabricaArquero();

        }


        return
         f.crearPersonaje(
                 nombre
         );

    }

}