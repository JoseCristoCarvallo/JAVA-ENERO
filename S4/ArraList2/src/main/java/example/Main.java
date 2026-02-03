package example;

import example.controllers.StudentController;
import example.models.Student;

/*
 * Main:
 *  - Clase con método main() que arranca la aplicación.
 *  - Crea StudentController, añade estudiantes y los imprime.
 */

public class Main {
    public static void main(String[] args) {

        // Crear el controlador (contiene la lista de estudiantes)
        StudentController datos = new StudentController();

        // Añadir estudiantes usando el método addStudent()
        datos.addStudent("Juan", "Perez", 20);
        datos.addStudent("Maria", "Gomez", 22);
        datos.addStudent("Luis", "Lopez", 19);

        // Recorrer la lista con un for-each (instrucción de control)
        // for (Tipo elemento : colección) { ... }
        for (Student student : datos.getStudents()) {
            System.out.println(student); // llama automáticamente a student.toString()
        }
    }
}
