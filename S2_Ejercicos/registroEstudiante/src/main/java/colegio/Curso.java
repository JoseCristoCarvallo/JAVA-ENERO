package colegio;

public class Curso {
    private String nombreCurso;
    private String docente;

    public Curso() {
    }

    public Curso(String nombreCurso, String docente) {
        this.nombreCurso = nombreCurso;
        this.docente = docente;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public String getDocente() {
        return docente;
    }

    public void setDocente(String docente) {
        this.docente = docente;
    }

    @Override
    public String toString() {
        return "Curso{" +
                "nombreCurso='" + nombreCurso + '\'' +
                ", docente='" + docente + '\'' +
                '}';
    }
}
