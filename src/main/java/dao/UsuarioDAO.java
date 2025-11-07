
package dao;
import conexion.Conexion;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    
    private final Connection conexion;
    
    public UsuarioDAO(){
        this.conexion = Conexion.getConexion();
    }
    
    public Usuario login(String nombreUsuario, String contraseña){
     String sql = "SELECT * FROM usuarios WHERE nombre = ? AND contraseña = ?";
     Usuario us = new Usuario();
    try( PreparedStatement ps = conexion.prepareStatement(sql)){
        ps.setString(1,nombreUsuario);
        ps.setString(2, contraseña);
        ResultSet rs = ps.executeQuery();
        
        if(rs.next()){
           us.setId(rs.getInt("id"));
           us.setNombre(rs.getString("nombre"));
           us.setContraseña(rs.getString("contraseña"));
           us.setRol(rs.getString("rol"));
           
           return us;
        }
        
    }catch(SQLException e){
        System.err.println("Error al insertar: " + e.getMessage());
        
    }
        return null;
    }
    
}
