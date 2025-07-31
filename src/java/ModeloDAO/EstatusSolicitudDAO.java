
package ModeloDAO;

import Modelo.EstatusSolicitud;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la tabla estatus_solicitud
 * Maneja operaciones CRUD con campos opcionales
 */
public class EstatusSolicitudDAO {
    
    /**
     * Crear un nuevo estatus de solicitud
     * @param estatus Objeto EstatusSolicitud con datos a insertar
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean crear(EstatusSolicitud estatus) {
        String sql = "INSERT INTO estatus_solicitud (nombre_estatus, descripcion, color, activo) VALUES (?, ?, ?, ?)";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, estatus.getNombreEstatus());
            
            // Manejar campos opcionales
            if (estatus.getDescripcion() != null) {
                ps.setString(2, estatus.getDescripcion());
            } else {
                ps.setNull(2, Types.LONGVARCHAR);
            }
            
            if (estatus.getColor() != null) {
                ps.setString(3, estatus.getColor());
            } else {
                ps.setNull(3, Types.VARCHAR);
            }
            
            if (estatus.getActivo() != null) {
                ps.setBoolean(4, estatus.getActivo());
            } else {
                ps.setNull(4, Types.BOOLEAN);
            }
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al crear estatus solicitud: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener estatus de solicitud por ID
     * @param idEstatus ID del estatus a buscar
     * @return Objeto EstatusSolicitud o null si no se encuentra
     */
    public EstatusSolicitud obtenerPorId(int idEstatus) {
        String sql = "SELECT id_estatus, nombre_estatus, descripcion, color, activo FROM estatus_solicitud WHERE id_estatus = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idEstatus);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    EstatusSolicitud estatus = new EstatusSolicitud();
                    estatus.setIdEstatus(rs.getInt("id_estatus"));
                    estatus.setNombreEstatus(rs.getString("nombre_estatus"));
                    
                    // Manejar campos opcionales que pueden ser null
                    estatus.setDescripcion(rs.getString("descripcion"));
                    estatus.setColor(rs.getString("color"));
                    
                    Boolean activo = rs.getObject("activo", Boolean.class);
                    estatus.setActivo(activo);
                    
                    return estatus;
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener estatus solicitud por ID: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Obtener todos los estatus de solicitud
     * @return Lista de todos los estatus
     */
    public List<EstatusSolicitud> obtenerTodos() {
        List<EstatusSolicitud> estatusList = new ArrayList<>();
        String sql = "SELECT id_estatus, nombre_estatus, descripcion, color, activo FROM estatus_solicitud ORDER BY nombre_estatus";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                EstatusSolicitud estatus = new EstatusSolicitud();
                estatus.setIdEstatus(rs.getInt("id_estatus"));
                estatus.setNombreEstatus(rs.getString("nombre_estatus"));
                
                // Manejar campos opcionales que pueden ser null
                estatus.setDescripcion(rs.getString("descripcion"));
                estatus.setColor(rs.getString("color"));
                
                Boolean activo = rs.getObject("activo", Boolean.class);
                estatus.setActivo(activo);
                
                estatusList.add(estatus);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener todos los estatus solicitud: " + e.getMessage());
        }
        
        return estatusList;
    }
    
    /**
     * Actualizar un estatus de solicitud existente
     * @param estatus Objeto EstatusSolicitud con datos actualizados
     * @return true si se actualizó correctamente, false en caso contrario
     */
    public boolean actualizar(EstatusSolicitud estatus) {
        String sql = "UPDATE estatus_solicitud SET nombre_estatus = ?, descripcion = ?, color = ?, activo = ? WHERE id_estatus = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, estatus.getNombreEstatus());
            
            // Manejar campos opcionales
            if (estatus.getDescripcion() != null) {
                ps.setString(2, estatus.getDescripcion());
            } else {
                ps.setNull(2, Types.LONGVARCHAR);
            }
            
            if (estatus.getColor() != null) {
                ps.setString(3, estatus.getColor());
            } else {
                ps.setNull(3, Types.VARCHAR);
            }
            
            if (estatus.getActivo() != null) {
                ps.setBoolean(4, estatus.getActivo());
            } else {
                ps.setNull(4, Types.BOOLEAN);
            }
            
            ps.setInt(5, estatus.getIdEstatus());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar estatus solicitud: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar un estatus de solicitud por ID
     * @param idEstatus ID del estatus a eliminar
     * @return true si se eliminó correctamente, false en caso contrario
     */
    public boolean eliminar(int idEstatus) {
        String sql = "DELETE FROM estatus_solicitud WHERE id_estatus = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idEstatus);
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar estatus solicitud: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener solo los estatus activos
     * @return Lista de estatus activos
     */
    public List<EstatusSolicitud> obtenerActivos() {
        List<EstatusSolicitud> estatusActivos = new ArrayList<>();
        String sql = "SELECT id_estatus, nombre_estatus, descripcion, color, activo FROM estatus_solicitud WHERE activo = 1 ORDER BY nombre_estatus";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                EstatusSolicitud estatus = new EstatusSolicitud();
                estatus.setIdEstatus(rs.getInt("id_estatus"));
                estatus.setNombreEstatus(rs.getString("nombre_estatus"));
                
                // Manejar campos opcionales que pueden ser null
                estatus.setDescripcion(rs.getString("descripcion"));
                estatus.setColor(rs.getString("color"));
                
                Boolean activo = rs.getObject("activo", Boolean.class);
                estatus.setActivo(activo);
                
                estatusActivos.add(estatus);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener estatus activos: " + e.getMessage());
        }
        
        return estatusActivos;
    }
}
