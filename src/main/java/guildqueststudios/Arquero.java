package guildqueststudios;

public class Arquero implements Personaje{


    private String nombre;

    private int nivel;

    private int vida;

    private int punteria;



    public Arquero(String nombre){

        this.nombre=nombre;

        nivel=1;

        vida=100;

        punteria=
         (int)(Math.random()*21)+70;

    }



    public int getPunteria(){

        return punteria;

    }



    @Override
    public String getNombre(){

        return nombre;

    }



    @Override
    public int getNivel(){

        return nivel;

    }



    @Override
    public int getVida(){

        return vida;

    }



    @Override
    public String getClasePersonaje(){

        return "Arquero";

    }



    @Override
    public void recibirDanio(int danio){

        vida-=danio;

    }



    @Override
    public void atacar(Personaje objetivo){

        objetivo.recibirDanio(

                punteria

        );

    }



    @Override
    public void subirNivel(){

        nivel++;

        punteria+=4;

    }



    @Override
    public void mostrarInfo(){


        System.out.println(

                nombre+
                " | Arquero"+
                " | Nivel "+
                nivel+
                " | Vida "+
                vida+
                " | Punteria "+
                punteria

        );


    }


}