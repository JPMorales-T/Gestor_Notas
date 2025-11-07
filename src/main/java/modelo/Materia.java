
package modelo;


public class Materia {
    private int id;
    private String materia;
    private int maestroId;

    public Materia() {
    }

    public Materia(int id, String materia, int maestroId) {
        this.id = id;
        this.materia = materia;
        this.maestroId = maestroId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public int getMaestroId() {
        return maestroId;
    }

    public void setMaestroId(int maestroId) {
        this.maestroId = maestroId;
    }
    
    @Override
    public String toString(){
        return materia;
    }
    
}
