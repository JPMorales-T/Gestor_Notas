
package dao;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Nota;
import modelo.V_Estudiante;

public class Parcial2DAO {
      private final Connection conexion;
    
    public Parcial2DAO(){
        this.conexion = Conexion.getConexion(); 
    }
    
    public List<V_Estudiante> ListarEstudiante(int id){
       String sql = "SELECT * FROM vista_estudiantes_materia WHERE id_materia = ?";
       List<V_Estudiante> lista = new ArrayList<>();
       
       try(PreparedStatement ps = conexion.prepareStatement(sql)){
           ps.setInt(1,id);
           ResultSet rs = ps.executeQuery();
           
           while(rs.next()){
               V_Estudiante est = new V_Estudiante();
               
               est.setEstudianteId(rs.getInt("id_estudiante"));
               est.setMateria(rs.getString("nombre_materia"));
               est.setNombreEstudiante(rs.getString("nombre_estudiante"));
               est.setNotaId(rs.getInt("id_nota"));
               est.setParcial2(notaParcial(rs.getInt("id_nota")));
               est.setEstado(rs.getString("estado"));
               
               lista.add(est);
           }
       }catch(SQLException e){
            System.err.println("no se encontraron estudiantes en esta materia " + e.getMessage());
       }
       
       
       
       return lista;
   }
   
   
   public int notaParcial(int id){
       String sql = "SELECT * FROM vista_detalle_notas_estudiante WHERE id_nota = ?";
       int nota = 0;
       
       try(PreparedStatement ps = conexion.prepareStatement(sql)){
           ps.setInt(1,id);
           ResultSet rs = ps.executeQuery();
           
           if(rs.next()){
               nota = rs.getInt("parcial2");
           }
       }catch(SQLException e){
            System.err.println("no se encontro la nota de este parcial " + e.getMessage());
       }
       
       return nota;
   }
           
   
   public boolean actualizarNota(int idNota, int nuevaNota, String nuevoEstado){
    String sql = "UPDATE notas SET parcial2 = ?, estado = ? WHERE id = ?";
    
    try(PreparedStatement ps = conexion.prepareStatement(sql)){
        ps.setInt(1, nuevaNota);
        ps.setString(2, nuevoEstado);
        ps.setInt(3, idNota);
        
        int filasAfectadas = ps.executeUpdate();
        
        return filasAfectadas > 0; // true si se actualizó correctamente
    }catch(SQLException e){
        System.err.println("Error al actualizar nota: " + e.getMessage());
        return false;
    }
}
   
   public Nota consultarNota(int id){
       String sql = "SELECT parcial2, estado FROM notas WHERE id = ?";
    Nota nota = null;
    
    try (PreparedStatement ps = conexion.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            nota = new Nota();
            nota.setId(id);
            nota.setParcial2(rs.getInt("parcial2"));
            nota.setEstado(rs.getString("estado"));
        }

    } catch (SQLException e) {
        System.err.println("Error al obtener nota: " + e.getMessage());
    }
    
    return nota;
   }
    
    
    
}
