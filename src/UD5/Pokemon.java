package UD5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Pokemon {
    private static final Random rd = new Random();
    private static final String[] POKEMONS_INICIALES = {"Charmander", "Bulbasur", "Squirtle"};
    private static final int PSMAX = 700;
    private static final int ATTKMAX = 500;

    private String nombre = POKEMONS_INICIALES[rd.nextInt(0,3)];;
    private int ps =  rd.nextInt(50,201);
    private int attk = rd.nextInt(20,201);
    private boolean shiny = rd.nextBoolean();
    private String alias = "No establecido";

    public Pokemon() {

    }

    public Pokemon(String alias) {
          setAlias(alias);
    }

    public Pokemon(String nombre, int ps, int attk, String alias) {
        this(nombre, ps, attk); //codigo que invoca a otro constructor
        setAlias(alias);
    }

    public Pokemon(String nombre, int ps, int attk) {
        setNombre(nombre);
        setPs(ps);
        setAttk(attk);
    }

    public Pokemon (Pokemon copia){
        setNombre(copia.nombre); //podría ser this.nombre = copia.nombre
        setPs(copia.ps);
        setAttk(copia.attk);
        this.shiny = copia.shiny; //deberíamos haber programado el setShiny
        setAlias(copia.alias + "-copia"); //cuidado sin set podría fallar por > 50


    }

    public int getPs() {
        return ps;
    }

    public boolean isShiny() {

        return shiny;
    }

    private void setPs(int ps) {
        if ((ps > 0) && (ps < PSMAX))
            this.ps = ps;
        else {
            System.out.println("Cantidad de ps inválida");
        }
    }
    private void setAttk(int attk) {
        if ((attk > 0) && (attk < ATTKMAX))
            this.attk = attk;
        else {
            System.out.println("Cantidad de attk inválida");
        }
    }

    private void setNombre(String nombre) {
        String[] pokemonsIniciales = {"Charmander", "Bulbasur", "Squirtle"};
        List<String> pokemonsList = new ArrayList<>(Arrays.asList(pokemonsIniciales));
        if (pokemonsList.contains(nombre)){
            this.nombre = nombre;
        }
    }

    public void setAlias(String alias) {
        if ((alias != null) && (!alias.isEmpty())&& (alias.length()<=50))
            this.alias = alias;
        else
            System.out.println("Alias inválido. Use textos de hasta 50 caracteres");
    }

    public void saludar(){
        System.out.println("Soy el pokemon " + nombre + " y tengo de vida " +
                ps + " y tengo de ataque " + attk + " y son shiny? " + shiny +
                " y mi alias actual es " + alias);
    }

    @Override
    public String toString() {
        return "Pokemon{" +
                "nombre='" + nombre + '\'' +
                ", ps=" + ps +
                ", attk=" + attk +
                ", shiny=" + shiny +
                ", alias='" + alias + '\'' +
                '}';
    }
}
