package UD5;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class JuegoPokemon {
    static void main() {
        Pokemon original = new Pokemon();
        Pokemon copia = new Pokemon(original);

        original.saludar();
        copia.saludar();


        List<Pokemon> misPokemon = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        for (int i = 0; i < 50; i++) {
            Pokemon pokemonNuevo = new Pokemon();
            //Pokemon pokemonTodosLosAtributosMal = new Pokemon("Nombre invalido",1000,1000,null);
            //pokemonTodosLosAtributosMal.setNombre() no es accesible, porque es private
            pokemonNuevo.setAlias("Pokemon" + i);
            pokemonNuevo.saludar();
            System.out.println(pokemonNuevo.getPs() + " - " + pokemonNuevo.isShiny());

            misPokemon.add(pokemonNuevo);
        }
        do{
            imprimirMenu();
            opcion = sc.nextInt();
            switch (opcion){
                case 1:
                    contarShiny(misPokemon);
                    break;
                case 2:
                    encontrarMasFuerte(misPokemon);
                    break;
                case 3:
                    eliminarMasDebil(misPokemon, sc);
                    break;
                case 4:
                    anadirNuevo(misPokemon);
                    break;
                case 5:
                    saludar(misPokemon);
                    break;
                case 0:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opción incorrecta");
            }


        }while (opcion != 0);



    }

    private static void anadirNuevo(List<Pokemon> misPokemon) {
        
    }

    private static void eliminarMasDebil(List<Pokemon> misPokemon, Scanner sc) {
        
    }

    private static void encontrarMasFuerte(List<Pokemon> misPokemon) {
        //recorrido del arraylist misPokemon con max ps
        int max = 0;
        for (Pokemon pokemon:misPokemon){
            if (pokemon.getPs()>max){
                max++;
            }
        }
        System.out.println("El pokemon más fuerte tiene " + max);
    }

    private static void contarShiny(List<Pokemon> misPokemon) {
        //recorrido del arraylist misPokemon con cuenta
        int cuenta = 0;
        for (Pokemon pokemon:misPokemon){
            if (pokemon.isShiny()){
                cuenta++;
            }
        }
        System.out.println("Tenemos " + cuenta + " pokemons shynies");
    }

    private static void saludar(List<Pokemon> misPokemon) {
        for (Pokemon p:misPokemon) {
            p.saludar();
            //System.out.println(p);
        }
    }


    public static void imprimirMenu(){
        System.out.println("\n--- MENÚ POKÉMON ---");
        System.out.println("1. Contar cuántos Pokémon shiny tengo");
        System.out.println("2. Encontrar al Pokémon más fuerte");
        System.out.println("3. Eliminar al Pokémon más débil");
        System.out.println("4. Crear un nuevo Pokémon");
        System.out.println("5. Que saluden todos los Pokémon que quedan");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }
}
