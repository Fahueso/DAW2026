package UD5;

public class JuegoEntrenador {
    public static void main(String[] args) {
        Entrenador yo = new Entrenador("Alfonso","Masculino","Azul");
        yo.capturarPokemon();
        yo.luchar();
        yo.descartarPokemon();
        yo.regalarObjeto();
        System.out.println(
                yo.getNombre() + " - " + yo.getEquipo() + " - " + yo.getCantidadPokemon() + " - " +
                yo.getNivel() + " - " + yo.getCantObjetos());

    }
}
