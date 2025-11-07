
package modelo;


public class V_Estudiante {
    private int notaId;
    private int estudianteId;
    private String nombreEstudiante;
    private String materia;
    private int maestroId;
    private int parcial1;
    private int parcial2;
    private int actividades;
    private int examenFinal;
    private int notaFinal;
    private String Semestre;
    private String Estado;

    public V_Estudiante() {
    }

    public V_Estudiante(int notaId, int estudianteId, String nombreEstudiante, String materia, int maestroId, int parcial1, int parcial2, int actividades, int examenFinal, int notaFinal, String Semestre, String Estado) {
        this.notaId = notaId;
        this.estudianteId = estudianteId;
        this.nombreEstudiante = nombreEstudiante;
        this.materia = materia;
        this.maestroId = maestroId;
        this.parcial1 = parcial1;
        this.parcial2 = parcial2;
        this.actividades = actividades;
        this.examenFinal = examenFinal;
        this.notaFinal = notaFinal;
        this.Semestre = Semestre;
        this.Estado = Estado;
    }

    public int getNotaId() {
        return notaId;
    }

    public void setNotaId(int notaId) {
        this.notaId = notaId;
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

    public int getExamenFinal() {
        return examenFinal;
    }

    public void setExamenFinal(int examenFinal) {
        this.examenFinal = examenFinal;
    }

    public int getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(int notaFinal) {
        this.notaFinal = notaFinal;
    }

    public String getSemestre() {
        return Semestre;
    }

    public void setSemestre(String Semestre) {
        this.Semestre = Semestre;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }

    public void calcularNotaFinal() {
    this.notaFinal = parcial1 + parcial2 + actividades + examenFinal;
    }

    @Override
    public String toString() {
        return  nombreEstudiante;
    }
    
    
    
}
