package example;

public class Estudiante {
    String nombre;
    String carrera;
    int edad;

    public Estudiante(String nombre, String carrera, int edad) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Nombre: "+ this.nombre.toUpperCase() + ", Carrera: " + this.carrera.toLowerCase()+ ", Email: "+ this.nombre.toLowerCase()+"@uav.edu.ni";
    }
}