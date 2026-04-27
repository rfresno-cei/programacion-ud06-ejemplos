package dao;

import modelo.Alumno;
import modelo.Curso;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AlumnoDAO {
    private String url = "jdbc:mysql://localhost:3306/pruebas";
    private String user = "root";
    private String password = "1234";

    public void insertarAlumno(Alumno a) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "insert into alumnos (nombre, edad) values " +
                    "(?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, a.getNombre());
            ps.setInt(2, a.getEdad());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void insertarCursosDeAlumno(Alumno a) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "insert into alumnos_cursos values (?, ?) " +
                    "on duplicate key update id_alumno = id_alumno";
            PreparedStatement ps = conn.prepareStatement(sql);
            for (Curso c : a.getCursos()) {
                ps.setInt(1, c.getId());
                ps.setInt(2, a.getId());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public List<Alumno> obtenerAlumnos() {
        List<Alumno> alumnos = new ArrayList<>();
        HashMap<Integer, Alumno> alumnosYa = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "select a.*, c.* from alumnos a left join alumnos_cursos ac " +
                    "on a.id = ac.id_alumno left join cursos c on c.id = ac.id_curso";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("a.id");
                Alumno a = null;
                if (!alumnosYa.containsKey(id)) {
                    String nombre = rs.getString("a.nombre");
                    int edad = rs.getInt("a.edad");
                    int id_curso = rs.getInt("c.id");
                    String nombreCurso = rs.getString("c.nombre");
                    a = new Alumno(id, nombre, edad, new ArrayList<>());
                    alumnos.add(a);
                    alumnosYa.put(id, a);
                } else {
                    a = alumnosYa.get(id);
                }
                Curso c = null;
                int id_curso = rs.getInt("c.id");
                if (id_curso != 0) {
                    String nombreCurso = rs.getString("c.nombre");
                    c = new Curso(id_curso, nombreCurso);
                    a.getCursos().add(c);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return alumnos;
    }

    // Obtener los alumnos sin cursos
    public List<Alumno> obtenerAlumnosSinCurso() {
        List<Alumno> alumnos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String query = "select a.* from alumnos a left join alumnos_cursos ac " +
                    "on a.id = ac.id_alumno where ac.id_curso is null";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("a.id");
                String nombre = rs.getString("a.nombre");
                int edad = rs.getInt("a.edad");
                List<Curso> cursos = new ArrayList<>();
                Alumno a = new Alumno(id, nombre, edad, cursos);
                alumnos.add(a);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return alumnos;
    }
}
