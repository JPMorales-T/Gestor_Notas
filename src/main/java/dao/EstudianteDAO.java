
package dao;

import conexion.Conexion;
import conexion.Sesion;
import java.sql.Connection;
import modelo.Estudiante;
import modelo.V_Estudiante;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


 
public class EstudianteDAO {
    
    private final Connection conexion;
    
    public EstudianteDAO(){
        this.conexion = Conexion.getConexion();
        
    }
    
    public Estudiante buscarEstudiante(int id){
      String sql = "SELECT * FROM estudiantes WHERE usuarios_id = ?";
      Estudiante es = new Estudiante();
      try(PreparedStatement ps = conexion.prepareStatement(sql)){
          ps.setInt(1,id);
          ResultSet rs = ps.executeQuery();
          
          if(rs.next()){
              es.setId(rs.getInt("id"));
              es.setNombre(rs.getString("nombre"));
              
              return es;
          }
          
      }catch(SQLException e){
        System.err.println("no se encontro estudiante " + e.getMessage());
        
      }
        
        
        return null;
    }
    
    
    public List<V_Estudiante> listar(int id,String semestre){
         String sql = "SELECT * FROM vista_detalle_notas_estudiante WHERE id_estudiante = ? AND semestre = ?";
        List<V_Estudiante> lista = new ArrayList<>();
        
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
          ps.setInt(1,id);
          ps.setString(2, semestre);
          ResultSet rs = ps.executeQuery();
          
          while(rs.next()){
             V_Estudiante est = new V_Estudiante();
             
             est.setMateria(rs.getString("materia"));
             est.setParcial1(rs.getInt("parcial1"));
             est.setParcial2(rs.getInt("parcial2"));
             est.setActividades(rs.getInt("actividades"));
             est.setExamenFinal(rs.getInt("final"));
             est.calcularNotaFinal();
             est.setEstado(rs.getString("estado"));
             
             lista.add(est);
          }
          
      }catch(SQLException e){
        System.err.println("no se encontro estudiante " + e.getMessage());
        
      }
 
        return lista;
    }
    
    
}
