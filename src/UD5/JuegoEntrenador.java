package UD5;

public class JuegoEntrenador {

    public static void main(String[] args) {
        Entrenador yo = new Entrenador("Alfonso", "Masculino", "Azul");
        yo.capturarPokemon();
        yo.luchar();
        yo.descartarPokemon();
        yo.regalarObjeto();
        for (int i=0;i<50;i++) {
            Entrenador otros = new Entrenador("Alfonso", "Masculino", "Azul");
            otros.capturarPokemon();
            otros.luchar();
            otros.descartarPokemon();
            otros.regalarObjeto();
        }
        System.out.println(
                yo.getNombre() + " - " + yo.getEquipo() + " - " + yo.getCantidadPokemon() + " - " +
                        yo.getNivel() + " - " + yo.getCantObjetos() + " - " + yo.getId() + " - " +
                        Entrenador.getContadorEntrenadores());
        //imprimirá Alfonso - Azul - 1 - 2 - 0 - 1 - 51, porque fue el entrenador primero, y en total
        //se crearon 51

    }
}
