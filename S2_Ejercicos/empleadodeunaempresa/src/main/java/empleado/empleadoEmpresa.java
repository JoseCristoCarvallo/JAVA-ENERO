package empleado;

public class empleadoEmpresa {
    private String nombre;
    private String cargo;
    private float salarioMensual;

    public empleadoEmpresa() {
    }

    public empleadoEmpresa(String nombre, String cargo, float salarioMensual) {
        this.nombre = nombre;
        this.cargo = cargo;
        this.salarioMensual = salarioMensual;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public float getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(float salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    @Override
    public String toString() {
        return "empleadoEmpresa{" +
                "nombre='" + nombre + '\'' +
                ", cargo='" + cargo + '\'' +
                ", salarioMensual=" + salarioMensual +
                '}';
    }

}
