package UD5;

import java.util.*;

public class Entrenador {
    private static final Random rd = new Random();
    private static int contadorEntrenadores = 0;
    private static final List<String> EQUIPOS = new ArrayList(Arrays.asList(new String[]{"Rojo", "Azul", "Amarillo"}));
    private int id;
    private String nombre;
    private int cantidadPokemon = 1;
    private String genero;
    private int nivel = 1;
    private int cantObjetos = 0;
    private final String equipo;

    public Entrenador(String nombre, String genero, String equipo) {
        setNombre(nombre);
        setGenero(genero);
        //comprobaciones equipo

        if (EQUIPOS.contains(equipo))
            this.equipo = equipo;
        else
            this.equipo = EQUIPOS.get(rd.nextInt(3));

        id= ++contadorEntrenadores;
    }

    public Entrenador (Entrenador copia){
        this(copia.nombre + "-clon", copia.genero, copia.equipo);
        this.nivel = copia.nivel;
    }


    public static int getContadorEntrenadores() {
        return contadorEntrenadores;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadPokemon() {
        return cantidadPokemon;
    }

    public String getGenero() {
        return genero;
    }

    public int getNivel() {
        return nivel;
    }

    public int getCantObjetos() {
        return cantObjetos;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setNombre(String nombre) {
        if ((nombre != null) && (!nombre.isEmpty())&& (nombre.length()<=50))
            this.nombre = nombre;
        else {
            System.out.println("Nombre inválido. Use textos de hasta 50 caracteres");
            this.nombre = "Entrenador" + rd.nextInt(100000);
        }
    }

    public void setGenero(String genero) {
        if ((genero != null) && (!genero.isEmpty())&& (genero.length()<=50))
            this.genero = genero;
        else {
            System.out.println("Genero inválido. Use textos de hasta 50 caracteres");
            this.genero = "Genero" + rd.nextInt(100000);
        }
    }

    public void capturarPokemon(){
        cantidadPokemon++;
    }

    public void luchar() {
        nivel++;
        cantObjetos++;
    }

    public void descartarPokemon(){
        if (cantidadPokemon>0)
            cantidadPokemon--;
    }
    public void regalarObjeto(){
        if (cantObjetos>0)
            cantObjetos--;
    }

    @Override
    public String toString() {
        return "Entrenador{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", cantidadPokemon=" + cantidadPokemon +
                ", genero='" + genero + '\'' +
                ", nivel=" + nivel +
                ", cantObjetos=" + cantObjetos +
                ", equipo='" + equipo + '\'' +
                "}\n";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Entrenador that = (Entrenador) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
