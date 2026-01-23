package colegio;

public class Estudiante {
    private String nombre;
    private String carnet;
    private String carrera;

    public Estudiante() {
    }

    public Estudiante(String nombre, String carnet, String carrera) {
        this.nombre = nombre;
        this.carnet = carnet;
        this.carrera = carrera;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", carnet='" + carnet + '\'' +
                ", carrera='" + carrera + '\'' +
                '}';
    }
}
