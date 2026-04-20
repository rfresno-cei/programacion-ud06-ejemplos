package dao;

import modelo.Alumno;
import modelo.Curso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {
    private String url = "jdbc:mysql://localhost:3306/pruebas";
    private String user = "root";
    private String password = "1234";

    public List<Curso> obtenerCursos() {
        List<Curso> cursos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "select * from cursos";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                Curso c = new Curso(id, nombre);
                cursos.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return cursos;
    }

    public Curso obtenerCurso(int id) {
        Curso c = null;
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "select * from cursos where id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int idd = rs.getInt("id");
                String nombre = rs.getString("nombre");
                c = new Curso(idd, nombre);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return c;
    }

    public void insertarCurso(Curso c) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "insert into cursos (nombre) values (?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, c.getNombre());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public List<Alumno> obtenerAlumnosDeCursoPorId(int id) {
        AlumnoDAO alumnoDAO = new AlumnoDAO();
        List<Alumno> alumnos = new ArrayList<>();
        List<Alumno> todos = alumnoDAO.obtenerAlumnos();
        for (Alumno alumno : todos) {
            for (Curso c : alumno.getCursos()) {
                if (c.getId() == id) {
                    alumnos.add(alumno);
                    break;
                }
            }
        }
        return alumnos;
    }
}
