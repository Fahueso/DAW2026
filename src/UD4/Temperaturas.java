package UD4;

import java.util.Scanner;

public class Temperaturas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            imprimirMenu();
            opcion = leerEntero(sc, "Elige una opción: ");


            switch (opcion) {
                case 1:
                    System.out.println("Has elegido la Opción 1.");
                    break;
                case 2:
                System.out.println("Has elegido la Opción 2.");
                    break;
                case 3:
                    System.out.println("Has elegido la Opción 3.");
                    break;
                case 4:
                    System.out.println("Has elegido la Opción 4.");
                    break;
                case 5:
                    System.out.println("Has elegido la Opción 5.");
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
        System.out.println("1. Opción 1");
        System.out.println("2. Opción 2");
        System.out.println("3. Opción 3");
        System.out.println("4. Opción 4");
        System.out.println("5. Opción 5");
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