package UD5;

import java.util.ArrayList;
import java.util.List;

public class JuegoEntrenador {

    public static void main(String[] args) {
        List<Entrenador> equipo = new ArrayList<>();
        Entrenador yo = new Entrenador("Alfonso", "Masculino", "Azul");
        yo.capturarPokemon();
        yo.luchar();



        Entrenador miclon = new Entrenador(yo);

        System.out.println(yo);
        System.out.println(miclon);

        for (int i=0;i<50;i++) {
            Entrenador nuevo = new Entrenador("Alfonso", "Masculino", "Azul");
            equipo.add(nuevo);
        }
        System.out.println(yo);
        System.out.println(equipo);
        System.out.println(Entrenador.getContadorEntrenadores());
        System.out.println(equipo.get(0) == equipo.get(1));
        System.out.println(equipo.get(0).equals(equipo.get(1)));

        System.out.println(equipo.contains(yo));
        equipo.remove(yo);
        System.out.println(equipo.size());
        System.out.println(equipo.indexOf(yo));

    }
}
