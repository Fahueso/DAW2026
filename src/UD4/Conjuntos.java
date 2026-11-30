package UD4;

import java.util.HashSet;
import java.util.Set;

public class Conjuntos {
    static void main() {

        HashSet<String> especies = new HashSet<>();

        especies.add("LeÃ³n");
        especies.add("Tigre");
        especies.add("Cebra");
        especies.add("LeÃ³n");
        especies.add("Elefante");
        especies.add("Tigre");

        System.out.println("Total de especies Ãºnicas: " + especies.size());


        System.out.printf("[");
        for (String especie : especies) {
            System.out.printf(especie+",");
        }
        System.out.printf("]");

    }
}