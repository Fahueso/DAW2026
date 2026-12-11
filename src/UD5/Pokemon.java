package UD5;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Pokemon {
    private String nombre;
    private int ps;
    private int attk;
    private boolean shiny;

    public Pokemon() {
        Random rd = new Random();

        String[] pokemonsIniciales = {"Charmander", "Bulbasur", "Squirtle"};
        this.nombre = pokemonsIniciales[rd.nextInt(0,3)];
        this.ps = rd.nextInt(50,201);
        this.attk = rd.nextInt(20,201);
        this.shiny = rd.nextBoolean();
    }

    public int getPs() {
        return ps;
    }

    public boolean isShiny() {

        return shiny;
    }

    public void saludar(){
        System.out.println("Soy el pokemon " + nombre + " y tengo de vida " +
                ps + " y tengo de ataque " + attk + " y son shiny? " + shiny);
    }
}
