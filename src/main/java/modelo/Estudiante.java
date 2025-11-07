package modelo;



public class Estudiante {
    
   private int id ;
   private String nombre;
   private String correo;
   private int semestreId;
   private int usuarioId;

    public Estudiante() {
    }

    public Estudiante(int id, String nombre, String correo, int semestreId, int usuarioId) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.semestreId = semestreId;
        this.usuarioId = usuarioId;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getSemestreId() {
        return semestreId;
    }

    public void setSemestreId(int semestreId) {
        this.semestreId = semestreId;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    @Override
    public String toString() {
        return nombre;
    }
   
    
    
    
}
