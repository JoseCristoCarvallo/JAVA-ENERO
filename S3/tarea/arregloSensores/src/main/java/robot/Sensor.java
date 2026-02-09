package robot;

public class Sensor {
    int id;
    double distancia;

    public Sensor() {
    }

    public Sensor(int id, double distancia) {
        this.id = id;
        this.distancia = distancia;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", distancia=" + distancia +
                '}';
    }
}
