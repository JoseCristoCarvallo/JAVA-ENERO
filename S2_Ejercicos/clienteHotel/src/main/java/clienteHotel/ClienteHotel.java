package clienteHotel;

public class ClienteHotel {
    String nombre;
    String nacionalidad;
    String cedula;

    public ClienteHotel() {
    }

    public ClienteHotel(String nombre, String nacionalidad, String cedula) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    @Override
    public String toString() {
        return "ClienteHotel{" +
                "nombre='" + nombre + '\'' +
                ", nacionalidad='" + nacionalidad + '\'' +
                ", cedula='" + cedula + '\'' +
                '}';
    }
}
