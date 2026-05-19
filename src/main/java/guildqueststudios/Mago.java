package guildqueststudios;

public class Mago implements Personaje{

    private String nombre;
    private int nivel;
    private int vida;
    private int mana;


    public Mago(String nombre){

        this.nombre=nombre;

        nivel=1;

        vida=100;

        mana=
          (int)(Math.random()*51)+50;

    }


    public int getMana(){

        return mana;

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

        return "Mago";

    }



    @Override
    public void recibirDanio(int danio){

        vida-=danio;

    }



    @Override
    public void atacar(Personaje objetivo){

        objetivo.recibirDanio(mana);

    }



    @Override
    public void subirNivel(){

        nivel++;

        mana+=5;

    }



    @Override
    public void mostrarInfo(){

        System.out.println(

                nombre+
                " | Mago"+
                " | Nivel "+
                nivel+
                " | Vida "+
                vida+
                " | Mana "+
                mana

        );

    }


}