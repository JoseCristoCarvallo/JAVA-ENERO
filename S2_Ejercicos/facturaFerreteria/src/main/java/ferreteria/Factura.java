package ferreteria;

public class Factura {
    String numeroCliente;
    String cliente;
    float monto;

    public Factura() {
    }

    public Factura(String numeroCliente, String cliente, float monto) {
        this.numeroCliente = numeroCliente;
        this.cliente = cliente;
        this.monto = monto;
    }

    public String getNumeroCliente() {
        return numeroCliente;
    }

    public void setNumeroCliente(String numeroCliente) {
        this.numeroCliente = numeroCliente;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public float getMonto() {
        return monto;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    @Override
    public String toString() {
        return "Factura{" +
                "numeroCliente='" + numeroCliente + '\'' +
                ", cliente='" + cliente + '\'' +
                ", monto=" + monto +
                '}';
    }
}
