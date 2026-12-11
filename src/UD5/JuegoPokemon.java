package UD5;

import java.util.ArrayList;
import java.util.List;

public class JuegoPokemon {
    static void main() {
        List<Pokemon> misPokemon = new ArrayList<>();
        for (int i=0;i<50;i++){
            Pokemon pokemonNuevo = new Pokemon();
            pokemonNuevo.saludar();
            System.out.println(pokemonNuevo.getPs() + " - " + pokemonNuevo.isShiny());

            misPokemon.add(pokemonNuevo);
        }

        // Menú, opcion 1 -> contar cuantos pokemons shiny tengo
        // Menú, opcion 2 -> encuentra al pokemon más fuerte
        // Menú opción 3 -> elimina al pokemon más debil
        // Menú opción 4 -> crear un nuevo pokemon
        // Menú opcion 5 -> Que saluden todos los pokemons que quedan
    }
}
