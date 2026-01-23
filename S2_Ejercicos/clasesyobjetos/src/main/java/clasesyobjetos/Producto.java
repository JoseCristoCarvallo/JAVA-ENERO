package clasesyobjetos;

public class Producto {
    private String codigo;
    private String nombre;
    private float precio;
    private int cantidad;

//constructores 1. vacio 2. con datos
    public Producto(){}

    public Producto(int cantidad, String nombre, String codigo, float precio) {
        this.cantidad = cantidad;
        this.nombre = nombre;
        this.codigo = codigo;
        this.precio = precio;

    }

//metodos getter and setter
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", cantidad=" + cantidad +
                '}';
    }
}
