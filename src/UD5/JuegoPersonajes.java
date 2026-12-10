package UD5;

import java.util.ArrayList;
import java.util.List;

public class JuegoPersonajes {
    static void main() {
        Personaje p1 = new Personaje();
        Personaje p2 = new Personaje();
        p1.nombre = "Heroe1";
        p1.nivel=0;
        p1.vida=200;
        p2.nombre = "Orco1";
        p2.nivel=0;
        p2.vida=200;
        p1.saludar();
        p2.saludar();
        p1.alimentarse(50);
        p2.recibirDano(20);
        p1.subirNivel();
        p1.saludar();
        p2.saludar();

        System.out.println("Saludando desde un arraylist");
        List<Personaje> personajes = new ArrayList<>();
        personajes.add(p1);
        personajes.add(p2);
        for (Personaje personaje:personajes){
            personaje.saludar(); //Saludará primero el Heroe1, y luego el Orco1
        }


    }
}
