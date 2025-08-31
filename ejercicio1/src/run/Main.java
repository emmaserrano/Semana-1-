package run;

import models.Coche;

public class Main {
    public static void main(String[] args) {
        // Crear un objeto de la clase Coche
        Coche coche = new Coche("KIA", "Seltos", 2025);

        // Mostrar datos del coche
        System.out.println(coche.mostrarDatos());
    }
}
