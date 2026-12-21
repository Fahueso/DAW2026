package UD5;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class JuegoPokemon {

    static void main() {

        List<Pokemon> misPokemon = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        for (int i = 0; i < 50; i++) {
            Pokemon pokemonNuevo = new Pokemon();
            pokemonNuevo.setAlias("Pokemon" + i);
            misPokemon.add(pokemonNuevo);
        }
        do{
            imprimirMenu();
            opcion = sc.nextInt();
            sc.nextLine();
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
                    anadirNuevo(misPokemon, sc);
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

    private static void anadirNuevo(List<Pokemon> misPokemon, Scanner sc) {
        System.out.println("Dime el nombre");
        String nombre = sc.nextLine();
        System.out.println("Dime el ps");
        int ps = sc.nextInt();
        sc.nextLine();
        System.out.println("Dime el attk");
        int attk = sc.nextInt();
        sc.nextLine();
        System.out.println("Dime el alias");
        String alias = sc.nextLine();
        misPokemon.add(new Pokemon(nombre, ps, attk,alias));
        
    }

    private static void eliminarMasDebil(List<Pokemon> misPokemon, Scanner sc) {
        if (!misPokemon.isEmpty()){
            Pokemon debil =misPokemon.getFirst();
            for (Pokemon p:misPokemon){
                if (p.getPs()< debil.getPs()){
                    debil = p;
                }
            }
            System.out.println("Desea eliminar a " + debil + "? (s/n)");
            String respuesta = sc.nextLine();
            if (respuesta.equalsIgnoreCase("S")) {
                misPokemon.remove(debil);
                System.out.println("Pokemon eliminado");
            }
        } else {
            System.out.println("Lista de pokemons estaba vacía");
        }
    }

    private static void encontrarMasFuerte(List<Pokemon> misPokemon) {
        //recorrido del arraylist misPokemon con max ps
        int max = 0;
        for (Pokemon pokemon:misPokemon){
            if (pokemon.getPs()>max){
                max= pokemon.getPs();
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
