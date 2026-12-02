package UD4;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Temperaturas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        List<Integer> arr = new ArrayList<>();
        int opcion = 0;

        do {
            imprimirMenu();
            opcion = leerEntero(sc, "Elige una opción: ");


            switch (opcion) {
                case 1:
                    anyadirTemperaturas(sc,rd,arr);
                    break;
                case 2:
                    listarTemperaturas(arr);
                    break;
                case 3:
                    mostrarFrecuencias(arr);
                    break;
                case 4:
                    eliminarRepetidos(sc, arr);
                    break;
                case 5:
                    estadisticasTemperaturas(arr);
                    break;
                case 6:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }


        } while (opcion != 6);

        sc.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Añadir temperaturas");
        System.out.println("2. Listar temperaturas");
        System.out.println("3. Mostrar frecuencias");
        System.out.println("4. Eliminar temperaturas repetidas");
        System.out.println("5. Estadísticas");
        System.out.println("6. Salir");
        System.out.print("Elige una opción: ");
    }

    private static String leerCadena(Scanner sc, String mensaje) {
        System.out.println("Dame la cadena " + mensaje);
        return sc.nextLine();
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("Error. Introduce un número válido: ");
            sc.next();
        }
        int numero = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer
        return numero;
    }

}