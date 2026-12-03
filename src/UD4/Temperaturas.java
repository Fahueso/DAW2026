package UD4;

import java.util.*;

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

    private static void mostrarFrecuencias(List<Integer> temp) {
        if (temp.isEmpty()){
            System.out.println("No se ha guardado ninguna temperaturas.");
        }else {
            HashMap<Integer, Integer> mapa = new HashMap<>();
            for (int temperatura : temp) {
                int valor;
                if (mapa.containsKey(temperatura)){
                    valor = mapa.get(temperatura);
                    valor ++;
                } else {
                    valor = 1;
                }
                mapa.put(temperatura, valor);
            }
            System.out.println(mapa);
        }
        
    }

    private static void eliminarRepetidos(Scanner sc, List<Integer> arr) {
        // Set<Integer> conjunto = new HashSet<>(arr);
        //arr.clear();
        //arr.addAll(conjunto)
        Set<Integer> conjunto = new HashSet<>();
        for (int elemento:arr)
            conjunto.add(elemento);

        if (conjunto.size()<arr.size()) { //hay elementos repetidos{
            if (leerSiNo(sc, "Eliminar repetidos")) {
                arr.clear();
                for (int elemento : conjunto) {
                    arr.add(elemento);
                }
            }
        } else {
            System.out.println("No hay elementos repetidos");
        }

    }

    private static void estadisticasTemperaturas(List<Integer> arr) {
        //System.out.println(Collections.max(arr));
        //System.out.println(Collections.min(arr));
        if ((arr != null) && (!arr.isEmpty())){
            int maximo = arr.get(0);
            int minimo = arr.get(0);

            for (int num : arr) {
                if (num > maximo) {
                    maximo = num;
                }
                if (num < minimo) {
                    minimo = num;
                }
            }

            System.out.println("Máximo: " + maximo);
            System.out.println("Mínimo: " + minimo);
        } else{
            System.out.println("Estaba vacío");
        }

    }

    private static void anyadirTemperaturas(Scanner sc, Random rd, List<Integer> arr) {
        int cantidad = leerEntero(sc, "Cuántas temperaturas quieres?");
        for (int i=0; i<cantidad; i++){
            arr.add(rd.nextInt(0,21)); //por ejemplo de  0 a 20
        }
    }

    private static void listarTemperaturas(List<Integer> arr) {
        System.out.println("\n=== TEMPERATURAS REGISTRADA ===");
        System.out.println(arr);
    }

    public static void imprimirMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Añadir temperaturas");
        System.out.println("2. Listar temperaturas");
        System.out.println("3. Mostrar frecuencias");
        System.out.println("4. Eliminar temperaturas repetidas");
        System.out.println("5. Estadísticas");
        System.out.println("6. Salir");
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

    private static boolean leerSiNo(Scanner sc, String mensaje) {
        boolean valido = false;
        boolean resultado = false;

        while (!valido) {
            System.out.println(mensaje + " (S/N)");
            String respuesta = sc.nextLine().trim();

            if (respuesta.equalsIgnoreCase("s") || respuesta.equalsIgnoreCase("si") || respuesta.equalsIgnoreCase("sí")) {
                resultado = true;
                valido = true;
            } else if (respuesta.equalsIgnoreCase("n") || respuesta.equalsIgnoreCase("no")) {
                resultado = false;
                valido = true;
            } else {
                System.out.println("Error: Por favor, responde con 'S' o 'N'.");
            }
        }

        return resultado;
    }

}

