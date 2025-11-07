
package modelo;


public class MateriaCantidad {
    private int id;
    private String Materia;
    private int alumnos;

    public MateriaCantidad() {
    }

    public MateriaCantidad(int id, String Materia, int alumnos) {
        this.id = id;
        this.Materia = Materia;
        this.alumnos = alumnos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMateria() {
        return Materia;
    }

    public void setMateria(String Materia) {
        this.Materia = Materia;
    }

    public int getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(int alumnos) {
        this.alumnos = alumnos;
    }
    
    
    
}
