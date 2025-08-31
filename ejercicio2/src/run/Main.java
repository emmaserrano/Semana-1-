package run;

import models.Libro;

public class Main {
    public static void main(String[] args) {

        //crear un objeto de la clase Libro
        Libro libro = new Libro("La Asistenta", "Freida McFadden", 344);

        //mostrar datos del coche
        System.out.println(libro.mostrarDescripcion());

    }

}
