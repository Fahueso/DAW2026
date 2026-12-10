package UD5;

// Definición de la Clase (El Molde)
public class Personaje {

    // ATRIBUTOS (Estado - Datos)
    private String nombre;
    private int vida;
    private int nivel;

    // MÉTODOS (Comportamiento - Acciones)
    public void saludar() {
        System.out.println("¡Hola! Soy " + nombre + " y tengo vida " + vida + " y tengo nivel " + nivel);
    }

    public void alimentarse(int puntos){
        vida+=puntos;
    }
    public void recibirDano(int puntos){
        vida-=puntos;
        if (vida <= 0) {
            vida = 0; // No dejamos que sea negativa
            System.out.println("[MUERTE] " + nombre + " ha sido derrotado.");
        } else {
            System.out.println("[DAÑO] " + nombre + " ha recibido " + puntos + " de daño. Vida restante: " + vida);
        }
    }
    public void subirNivel(){
        nivel++;
    }
    public void cambiarNombre(String nombre){
        this.nombre = nombre;
    }
    public void establecerVida(int nuevaVida){
        if (nuevaVida >0)
            this.vida = nuevaVida;
        else
            System.out.println("vida incorrecta. No actualizamos");
    }
}