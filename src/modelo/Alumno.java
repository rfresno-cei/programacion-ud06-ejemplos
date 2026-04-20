package modelo;

import java.util.List;

public class Alumno {
    private int id;
    private String nombre;
    private int edad;
    private List<Curso> cursos;

    public Alumno(int id, String nombre, int edad, List<Curso> cursos) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.cursos = cursos;
    }

    public Alumno() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", cursos=" + cursos +
                '}';
    }
}
