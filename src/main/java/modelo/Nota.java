
package modelo;


public class Nota {
    private int id;
    private int parcial1;
    private int parcial2;
    private int actividades;
    private int notaFinal;
    private int estudianteId;
    private int materiaId;
    private int semestreId;
    private String estado;

    public Nota() {
    }

    public Nota(int id, int parcial1, int parcial2, int actividades, int notaFinal, int estudianteId, int materiaId, int semestreId, String estado) {
        this.id = id;
        this.parcial1 = parcial1;
        this.parcial2 = parcial2;
        this.actividades = actividades;
        this.notaFinal = notaFinal;
        this.estudianteId = estudianteId;
        this.materiaId = materiaId;
        this.semestreId = semestreId;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getParcial1() {
        return parcial1;
    }

    public void setParcial1(int parcial1) {
        this.parcial1 = parcial1;
    }

    public int getParcial2() {
        return parcial2;
    }

    public void setParcial2(int parcial2) {
        this.parcial2 = parcial2;
    }

    public int getActividades() {
        return actividades;
    }

    public void setActividades(int actividades) {
        this.actividades = actividades;
    }

    public int getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(int notaFinal) {
        this.notaFinal = notaFinal;
    }

    public int getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(int estudianteId) {
        this.estudianteId = estudianteId;
    }

    public int getMateriaId() {
        return materiaId;
    }

    public void setMateriaId(int materiaId) {
        this.materiaId = materiaId;
    }

    public int getSemestreId() {
        return semestreId;
    }

    public void setSemestreId(int semestreId) {
        this.semestreId = semestreId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
    
}
