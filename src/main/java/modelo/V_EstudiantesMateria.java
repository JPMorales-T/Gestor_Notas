
package modelo;


public class V_EstudiantesMateria {
    private int materiaId;
    private String nombreMateria;
    private int estudianteId;
    private String nombreEstudiante;
    private int notaId;
    private String estado;
    private int semestreId;

    public V_EstudiantesMateria() {
    }

    public V_EstudiantesMateria(int materiaId, String nombreMateria, int estudianteId, String nombreEstudiante, int notaId, String estado, int semestreId) {
        this.materiaId = materiaId;
        this.nombreMateria = nombreMateria;
        this.estudianteId = estudianteId;
        this.nombreEstudiante = nombreEstudiante;
        this.notaId = notaId;
        this.estado = estado;
        this.semestreId = semestreId;
    }

    public int getMateriaId() {
        return materiaId;
    }

    public void setMateriaId(int materiaId) {
        this.materiaId = materiaId;
    }

    public String getNombreMateria() {
        return nombreMateria;
    }

    public void setNombreMateria(String nombreMateria) {
        this.nombreMateria = nombreMateria;
    }

    public int getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(int estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public int getNotaId() {
        return notaId;
    }

    public void setNotaId(int notaId) {
        this.notaId = notaId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getSemestreId() {
        return semestreId;
    }

    public void setSemestreId(int semestreId) {
        this.semestreId = semestreId;
    }
    
    
    
    
    
    
}
