package UD5;

import java.util.ArrayList;
import java.util.List;

public class JuegoPersonajes {
    static void main() {
        Personaje p1 = new Personaje();
        Personaje p2 = new Personaje();
        p1.cambiarNombre("Heroe1");
        p1.subirNivel();
        p1.establecerVida(200);
        p2.cambiarNombre("Orco1");
        p2.subirNivel();
        p2.establecerVida(200);
        p1.saludar();
        p2.saludar();
        p1.alimentarse(50);
        p2.recibirDano(2000);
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
