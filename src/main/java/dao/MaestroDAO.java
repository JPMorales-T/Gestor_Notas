
package dao;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Maestro;
import modelo.Materia;
import modelo.MateriaCantidad;


public class MaestroDAO {
       
    private final Connection conexion;
    
    public MaestroDAO(){
        this.conexion = Conexion.getConexion(); 
    }
    
    
    public Maestro buscarMaestro(int id){
      String sql = "SELECT * FROM maestros WHERE usuarios_id = ?";
      Maestro es = new Maestro();
      try(PreparedStatement ps = conexion.prepareStatement(sql)){
          ps.setInt(1,id);
          ResultSet rs = ps.executeQuery();
          
          if(rs.next()){
              es.setId(rs.getInt("id"));
              es.setMaestro(rs.getString("nombre"));
              
              return es;
          }
          
      }catch(SQLException e){
        System.err.println("no se encontro estudiante " + e.getMessage());
        
      }
        
        
        return null;
    }
    
    public List<MateriaCantidad> listaralumnos(int id){
        String sql = "SELECT * FROM vista_materia_cantidad_alumnos WHERE id_maestro = ?";
        List<MateriaCantidad> lista = new ArrayList<>();
        
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                MateriaCantidad materia = new MateriaCantidad();
                
                materia.setId(rs.getInt("id_materia"));
                materia.setMateria(rs.getString("nombre_materia"));
                materia.setAlumnos(rs.getInt("cantidad_alumnos"));
                
                lista.add(materia);
            }
            
            
        }catch(SQLException e){
             System.err.println("no se encontraron alumnos asignados a esta materia " + e.getMessage());
        }
        
        return lista;
    }
    
    public List<Materia> listarMaterias(int id){
        String sql = "SELECT * FROM materias WHERE maestros_id = ?";
        List<Materia> materias = new ArrayList<>();
        
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Materia mat = new Materia();
                
               mat.setId(rs.getInt("id")); 
               mat.setMateria(rs.getString("nombre"));
               
               materias.add(mat);
            }
            
        }catch(SQLException e){
        System.err.println("no se encontraron materias asignadas a este maestro " + e.getMessage());
        
      }
        
        
        return materias;
    }
    
    
   
    
    
}
