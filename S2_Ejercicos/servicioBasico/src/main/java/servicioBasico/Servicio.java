package servicioBasico;

public class Servicio {
    String tipoServicio;
    float consumo;

    public Servicio() {
    }

    public Servicio(String tipoServicio, float consumo) {
        this.tipoServicio = tipoServicio;
        this.consumo = consumo;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public float getConsumo() {
        return consumo;
    }

    public void setConsumo(float consumo) {
        this.consumo = consumo;
    }

    @Override
    public String toString() {
        return "Servicio{" +
                "tipoServicio='" + tipoServicio + '\'' +
                ", consumo=" + consumo +
                '}';
    }
}
