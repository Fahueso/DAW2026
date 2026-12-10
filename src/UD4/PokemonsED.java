package UD4;

import java.util.*;

public class PokemonsED {
    static void main() {
        Map<String, Integer> pokemons = new HashMap<>();
        List<String> historial = new ArrayList<>();
        Random rd = new Random();

        //opcion 1 -> Inserciones por add
        Set<String> pokedex = new HashSet<>();
        pokedex.add("Charmander");
        pokedex.add("Bulbasur");
        pokedex.add("Squirtle");
        pokedex.add("Pikachu");
        pokedex.add("Eevee");
        pokedex.add("Geodude");

//        opcion 2 -> A partir de un array, con el método addAll de Collection
//        Set<String> pokedex = new HashSet<>();
//        String[] pokemonsIniciales = {"Charmander", "Bulbasur", "Squirtle"};
//        pokedex.addAll(Arrays.asList(pokemonsIniciales));

//        opcion 3 -> A partir de un array, usando el Constructor
//        String[] pokemonsIniciales = {"Charmander", "Bulbasur", "Squirtle"};
//        Set<String> pokedex = new HashSet<>(Arrays.asList(pokemonsIniciales));


        // Suponemos un evento de coger mi primer charmander con 100PS
        pokemons.put("Charmander", 100);
        historial.add("Capturado un Charmander de 100 PS");

        // Suponemos un evento de coger mi primer charmander con 150PS
        int psMaxActual = pokemons.get("Charmander");  //me dará 100
        if (psMaxActual < 150){
            pokemons.put("Charmander", 150); //actualizará
        }
        historial.add("Capturado un Charmander de 150 PS");

        //Evento de coger un pokemon aleatorio con ps aleatorio en entre 50 y 200

        for (int i=0;i<50;i++) {
            int psAleatorio = rd.nextInt(50, 201);
            int pokemonAleatorio = rd.nextInt(0, pokedex.size());
            List<String> pokedexList = new ArrayList<>();
            pokedexList.addAll(pokedex);
            String pokemonCapturar = pokedexList.get(pokemonAleatorio);

            //codigo mejorable
            if (pokemons.containsKey(pokemonCapturar)) {
                psMaxActual = pokemons.get(pokemonCapturar);
                if (psMaxActual < psAleatorio) {
                    pokemons.put(pokemonCapturar, psAleatorio); //actualizará
                }
            } else {
                pokemons.put(pokemonCapturar, psAleatorio); //insertará
            }

            historial.add("Capturado un " + pokemonCapturar + " de " +  psAleatorio + " PS");

        }

        // imprimir el historial
        System.out.println(historial);

        //imprimir todos nuestros pokemons con su PS

        for(Map.Entry<String, Integer> pokemon: pokemons.entrySet()){
            System.out.println(pokemon.getKey() + " -> " + pokemon.getValue());
        }







    }
}
