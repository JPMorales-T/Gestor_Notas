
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

public class FinalDAO {
     private final Connection conexion;
    
    public FinalDAO(){
        this.conexion = Conexion.getConexion(); 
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
               est.setParcial1(notaParcial(est.getNotaId()));
               est.setParcial2(notaParcial2(est.getNotaId()));
               est.setActividades(notaActividades(est.getNotaId()));
               est.setExamenFinal(notaFinal(est.getNotaId()));
               est.calcularNotaFinal();
               est.setEstado(rs.getString("estado"));
               
               lista.add(est);
           }
       }catch(SQLException e){
            System.err.println("no se encontraron estudiantes en esta materia " + e.getMessage());
       }
       
       
       
       return lista;
   }
    
    public int notaParcial(int id){
       String sql = "SELECT parcial1 FROM vista_detalle_notas_estudiante WHERE id_nota = ?";
       int nota = 0;
       
       try(PreparedStatement ps = conexion.prepareStatement(sql)){
           ps.setInt(1,id);
           ResultSet rs = ps.executeQuery();
           
           if(rs.next()){
               nota = rs.getInt("parcial1");
           }
       }catch(SQLException e){
            System.err.println("no se encontro la nota de actividades " + e.getMessage());
       }
       
       return nota;
   }
    public int notaParcial2(int id){
       String sql = "SELECT parcial2 FROM vista_detalle_notas_estudiante WHERE id_nota = ?";
       int nota = 0;
       
       try(PreparedStatement ps = conexion.prepareStatement(sql)){
           ps.setInt(1,id);
           ResultSet rs = ps.executeQuery();
           
           if(rs.next()){
               nota = rs.getInt("parcial2");
           }
       }catch(SQLException e){
            System.err.println("no se encontro la nota de actividades " + e.getMessage());
       }
       
       return nota;
   }
   
   
   public int notaActividades(int id){
       String sql = "SELECT actividades FROM vista_detalle_notas_estudiante WHERE id_nota = ?";
       int nota = 0;
       
       try(PreparedStatement ps = conexion.prepareStatement(sql)){
           ps.setInt(1,id);
           ResultSet rs = ps.executeQuery();
           
           if(rs.next()){
               nota = rs.getInt("actividades");
           }
       }catch(SQLException e){
            System.err.println("no se encontro la nota de actividades " + e.getMessage());
       }
       
       return nota;
   }
   
   public int notaFinal(int id){
       String sql = "SELECT final FROM vista_detalle_notas_estudiante WHERE id_nota = ?";
       int nota = 0;
       
       try(PreparedStatement ps = conexion.prepareStatement(sql)){
           ps.setInt(1,id);
           ResultSet rs = ps.executeQuery();
           
           if(rs.next()){
               nota = rs.getInt("final");
           }
       }catch(SQLException e){
            System.err.println("no se encontro la nota de este final " + e.getMessage());
       }
       
       return nota;
   }
           
   
  public boolean actualizarNota(int idNota, int nuevaNota,int examenFinal, String nuevoEstado){
    String sql = "UPDATE notas SET actividades = ?, estado = ?, final= ? WHERE id = ?";
    
    try(PreparedStatement ps = conexion.prepareStatement(sql)){
        ps.setInt(1, nuevaNota);
        ps.setString(2, nuevoEstado);
        ps.setInt(3, examenFinal);
        ps.setInt(4, idNota);
        
        int filasAfectadas = ps.executeUpdate();
        
        return filasAfectadas > 0; // true si se actualizó correctamente
    }catch(SQLException e){
        System.err.println("Error al actualizar nota: " + e.getMessage());
        return false;
    }
}
   
   public Nota consultarNota(int id){
       String sql = "SELECT * FROM notas WHERE id = ?";
    Nota nota = null;
    
    try (PreparedStatement ps = conexion.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            nota = new Nota();
            nota.setId(id);
            nota.setParcial1(rs.getInt("parcial1"));
            nota.setParcial2(rs.getInt("parcial2"));
            nota.setActividades(rs.getInt("actividades"));
            nota.setNotaFinal(rs.getInt("final"));
            nota.setEstado(rs.getString("estado"));
        }

    } catch (SQLException e) {
        System.err.println("Error al obtener nota: " + e.getMessage());
    }
    
    return nota;
   }
}
