package UD5;

// Definición de la Clase (El Molde)
public class Personaje {

    // ATRIBUTOS (Estado - Datos)
    String nombre;
    int vida;
    int nivel;

    // MÉTODOS (Comportamiento - Acciones)
    void saludar() {
        System.out.println("¡Hola! Soy " + nombre + " y tengo vida " + vida + " y tengo nivel " + nivel);
    }

    void alimentarse(int puntos){
        vida+=puntos;
    }
    void recibirDano(int puntos){
        vida-=puntos;
    }
    void subirNivel(){
        nivel++;
    }
}