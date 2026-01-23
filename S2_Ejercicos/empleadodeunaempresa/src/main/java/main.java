import empleado.empleadoEmpresa;

public class main {
    public static void main(String[] args) {

        empleadoEmpresa empleado1 = new empleadoEmpresa("GlenMateo","Recepcionista",100f);
        System.out.println(empleado1);
        float salarioAnual= 12f;
        empleado1.setSalarioMensual(empleado1.getSalarioMensual()*12);

        System.out.println(empleado1);





    }
}
