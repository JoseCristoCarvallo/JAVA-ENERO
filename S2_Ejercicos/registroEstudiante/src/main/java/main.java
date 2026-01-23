import colegio.Curso;
import colegio.Estudiante;

public class main {
    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Vector","001E","Marketing");
        Curso curso1 = new Curso(" Diseño","Oscar Carranza");
        System.out.println(estudiante1);
        System.out.println(curso1);

        estudiante1.setCarrera(estudiante1.getCarrera()+ curso1.getNombreCurso());
        System.out.println(estudiante1);




    }
}


