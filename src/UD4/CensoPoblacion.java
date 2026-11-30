package UD4;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CensoPoblacion {
    public static void main(String[] args) {
        HashMap<String, String> censo = new HashMap<>();

        // 1. Inserción (put)
        censo.put("1111A", "Ana López");
        censo.put("2222B", "Carlos Ruiz");

        // Sobrescritura si la clave existe
        censo.put("1111A", "Ana López García");

        // 2. Recuperación (get)
        System.out.println("Nombre: " + censo.get("2222B"));

        // 3. Recorrido ineficiente
        Set<String> dnis = censo.keySet();
        for(String dni:dnis){
            System.out.println("El " + dni + " corresponde a " + censo.get(dni));

        }
        //4. Recorrido eficiente (funciona igual que el anterior)
        for(Map.Entry<String, String> entrada: censo.entrySet()){
            System.out.println("La persona con dni " + entrada.getKey() + " se llama " + entrada.getValue());
        }

    }
}