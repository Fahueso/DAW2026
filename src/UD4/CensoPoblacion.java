package UD4;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class CensoPoblacion {
    public static void main(String[] args) {
        HashMap<String, String> censo = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int opcion=0;

        do{
            imprimirMenu();
            opcion = leerOpcion(sc);
            switch (opcion){
                case 1:
                    altaPersonaCenso(sc, censo);
                    break;
                case 2:
                    listarCenso(censo);
                    break;
                case 3:
                    actualizarPersonaCenso(sc, censo);
                    break;
                case 4:
                    eliminarPersonaCenso(sc, censo);
                    break;
                case 5:
                    System.out.println("Saliendo del programa");
                    break;
                default:
                    System.out.println("Opción incorrecta");
                    break;
            }

        }while(opcion!=5);


    }

    private static void eliminarPersonaCenso(Scanner sc, HashMap<String, String> censo) {
        String dni = leerCadena(sc,"DNI");
        if (censo.containsKey(dni)){
            censo.remove(dni);
        } else {
            System.out.println("Usted no estaba en el censo");
        }

    }

    private static void actualizarPersonaCenso(Scanner sc, HashMap<String, String> censo) {
        //comprobamos si esta
        String dni = leerCadena(sc,"DNI");
        if (censo.containsKey(dni)){
            String nombre = leerCadena(sc, "Nuevo nombre");
            censo.put(dni,nombre);
            System.out.println("Nombre actualizado");
        } else {
            System.out.println("Utilice la opción 1, no está en el censo");
        }


    }

    private static void listarCenso(HashMap<String, String> censo) {
        for (Map.Entry<String, String> elemento : censo.entrySet()){
            System.out.println(elemento.getKey() + " - " + elemento.getValue());
        }

    }

    private static void altaPersonaCenso(Scanner sc, HashMap<String, String> censo) {
        String key = leerCadena(sc,"DNI");
        String value = leerCadena(sc,"Nombre");
        if(censo.put(key, value)!=null){
            System.out.println("Alta registrada");
        } else {
            System.out.println("Alta fallida");
        }


    }

    private static String leerCadena(Scanner sc, String cadena) {
        System.out.println("Dame la cadena " + cadena);
        return sc.nextLine();
    }

    private static int leerOpcion(Scanner sc) {
        System.out.println("Introduce una opción");
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    private static void imprimirMenu() {
        System.out.println("""
                1. Alta
                2. Lista
                3. Actualiza
                4. Elimina
                5. Salir
                """);

    }
}