
package modelo;

public class Maestro {
    private int id;
    private String maestro;
    private String correo;
    private int usuarioId;

    public Maestro() {
    }

    public Maestro(int id, String maestro, String correo, int usuarioId) {
        this.id = id;
        this.maestro = maestro;
        this.correo = correo;
        this.usuarioId = usuarioId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaestro() {
        return maestro;
    }

    public void setMaestro(String maestro) {
        this.maestro = maestro;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }
    
    
}
