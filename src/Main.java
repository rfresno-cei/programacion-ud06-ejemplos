import dao.AlumnoDAO;
import dao.CursoDAO;
import modelo.Alumno;
import modelo.Curso;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        CursoDAO cursoDAO = new CursoDAO();
        AlumnoDAO alumnoDAO = new AlumnoDAO();
        System.out.println(cursoDAO.obtenerAlumnosDeCursoPorId(3));
    }
}