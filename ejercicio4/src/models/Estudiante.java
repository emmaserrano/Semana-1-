package models;

public class Estudiante {

    // Atributos
    private String nombre;
    private String matricula;
    private double promedio;

    // Constructores

    public Estudiante() {
    }

    public Estudiante(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    // Metodo para verificar si aprobo
    public boolean aprobo() {
        return promedio >= 70;
    }

    // Metodo de descripcion
    public String descripcion() {
        return "Nombre: " + nombre +
                "\nMatricula: " + matricula +
                "\nPromedio: " + promedio +
                "\nEstado: " + (aprobo() ? "Aprobado " : "Reprobado ");
    }

    @Override
    public String toString() {
        return descripcion();
    }
}