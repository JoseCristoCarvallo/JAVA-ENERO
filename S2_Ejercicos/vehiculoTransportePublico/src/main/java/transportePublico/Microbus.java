package transportePublico;

public class Microbus {
    String placa;
    String ruta;
    int capacidad;

    public Microbus() {
    }

    public Microbus(String placa, String ruta, int capacidad) {
        this.placa = placa;
        this.ruta = ruta;
        this.capacidad = capacidad;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return "Microbus{" +
                "placa='" + placa + '\'' +
                ", ruta='" + ruta + '\'' +
                ", capacidad=" + capacidad +
                '}';
    }
}
