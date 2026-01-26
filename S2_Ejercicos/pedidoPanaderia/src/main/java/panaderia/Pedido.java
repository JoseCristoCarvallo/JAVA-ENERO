package panaderia;

public class Pedido {
    String codigoPedido;
    String nombreCliente;
    String estado;

    public Pedido() {
    }

    public Pedido(String codigoPedido, String nombreCliente, String estado) {
        this.codigoPedido = codigoPedido;
        this.nombreCliente = nombreCliente;
        this.estado = estado;
    }

    public String getCodigoPedido() {
        return codigoPedido;
    }

    public void setCodigoPedido(String codigoPedido) {
        this.codigoPedido = codigoPedido;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "codigoPedido='" + codigoPedido + '\'' +
                ", nombreCliente='" + nombreCliente + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
