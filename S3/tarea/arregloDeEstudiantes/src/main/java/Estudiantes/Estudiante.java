package Estudiantes;

public class Estudiante {
    String nombre;
    int edad;
    Double notaFinal;

    public Estudiante() {
    }

    public Estudiante(String nombre, int edad, Double notaFinal) {
        this.nombre = nombre;
        this.edad = edad;
        this.notaFinal = notaFinal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(Double notaFinal) {
        this.notaFinal = notaFinal;
    }

    @Override
    public String toString() {
        return "(" + nombre + " edad: " + edad + " nota: "+ notaFinal+ ")";

    }
}
