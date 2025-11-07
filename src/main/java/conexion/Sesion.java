
package conexion;

import modelo.Usuario;

public class Sesion {
    private static int idUsuario;
    private static String rol;
    private static String nombreUsuario;
    private static int idMateria;
    
    public static void iniciarSesion(Usuario usuario){
        idUsuario = usuario.getId();
        rol = usuario.getRol();
        nombreUsuario = usuario.getNombre();
        idMateria = 0;
    }

    public static int getIdUsuario() {
        return idUsuario;
    }

    public static String getRol() {
        return rol;
    }

    public static String getNombreUsuario() {
        return nombreUsuario;
    }

    public static int getIdMateria() {
        return idMateria;
    }

    public static void setIdMateria(int idMateria) {
        Sesion.idMateria = idMateria;
    }
    
    
    
    public static void cerrarSesion(){
       idUsuario = 0;
       rol = null;
       nombreUsuario = null;
    }
}
