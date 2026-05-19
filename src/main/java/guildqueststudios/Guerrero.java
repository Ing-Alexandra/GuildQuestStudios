package guildqueststudios;

public class Guerrero implements Personaje {

    private String nombre;
    private int nivel;
    private int vida;
    private int fuerza;

    public Guerrero(String nombre){

        this.nombre = nombre;
        this.nivel = 1;
        this.vida = 100;

        this.fuerza =
                (int)(Math.random()*6)+15;

    }

    public int getFuerza(){

        return fuerza;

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

        return "Guerrero";

    }


    @Override
    public void recibirDanio(int danio){

        vida -= danio;

        if(vida<0){

            vida=0;

        }

    }


    @Override
    public void atacar(Personaje objetivo){

        objetivo.recibirDanio(fuerza);

        System.out.println(
                nombre+
                " ataca con daño "
                +fuerza
        );

    }


    @Override
    public void subirNivel(){

        nivel++;

        fuerza+=3;

        vida+=10;

    }


    @Override
    public void mostrarInfo(){

        System.out.println(
                nombre+
                " | Guerrero"+
                " | Nivel "+
                nivel+
                " | Vida "+
                vida+
                " | Fuerza "+
                fuerza
        );

    }

}