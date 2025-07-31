
package ModeloDAO;

import Modelo.HistorialSolicitud;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la tabla historial_solicitud
 * Maneja operaciones CRUD con campos opcionales y FK a solicitud_pedido y usuario
 */
public class HistorialSolicitudDAO {
    
    /**
     * Crear un nuevo registro de historial
     * @param historial Objeto HistorialSolicitud con datos a insertar
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean crear(HistorialSolicitud historial) {
        String sql = "INSERT INTO historial_solicitud (id_solicitud, accion, fecha_accion, id_usuario_accion, observaciones) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, historial.getIdSolicitud());
            ps.setString(2, historial.getAccion());
            ps.setTimestamp(3, historial.getFechaAccion());
            
            // Manejar campos opcionales
            if (historial.getIdUsuarioAccion() != null) {
                ps.setInt(4, historial.getIdUsuarioAccion());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            
            if (historial.getObservaciones() != null) {
                ps.setString(5, historial.getObservaciones());
            } else {
                ps.setNull(5, Types.LONGVARCHAR);
            }
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al crear historial solicitud: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener historial por ID
     * @param idHistorial ID del historial a buscar
     * @return Objeto HistorialSolicitud o null si no se encuentra
     */
    public HistorialSolicitud obtenerPorId(int idHistorial) {
        String sql = "SELECT id_historial, id_solicitud, accion, fecha_accion, id_usuario_accion, observaciones FROM historial_solicitud WHERE id_historial = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idHistorial);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    HistorialSolicitud historial = new HistorialSolicitud();
                    historial.setIdHistorial(rs.getInt("id_historial"));
                    historial.setIdSolicitud(rs.getInt("id_solicitud"));
                    historial.setAccion(rs.getString("accion"));
                    historial.setFechaAccion(rs.getTimestamp("fecha_accion"));
                    
                    // Manejar campos opcionales que pueden ser null
                    Integer idUsuarioAccion = rs.getObject("id_usuario_accion", Integer.class);
                    historial.setIdUsuarioAccion(idUsuarioAccion);
                    
                    historial.setObservaciones(rs.getString("observaciones"));
                    
                    return historial;
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener historial por ID: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Obtener todos los registros de historial
     * @return Lista de todos los historiales
     */
    public List<HistorialSolicitud> obtenerTodos() {
        List<HistorialSolicitud> historiales = new ArrayList<>();
        String sql = "SELECT id_historial, id_solicitud, accion, fecha_accion, id_usuario_accion, observaciones FROM historial_solicitud ORDER BY fecha_accion DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                HistorialSolicitud historial = new HistorialSolicitud();
                historial.setIdHistorial(rs.getInt("id_historial"));
                historial.setIdSolicitud(rs.getInt("id_solicitud"));
                historial.setAccion(rs.getString("accion"));
                historial.setFechaAccion(rs.getTimestamp("fecha_accion"));
                
                // Manejar campos opcionales que pueden ser null
                Integer idUsuarioAccion = rs.getObject("id_usuario_accion", Integer.class);
                historial.setIdUsuarioAccion(idUsuarioAccion);
                
                historial.setObservaciones(rs.getString("observaciones"));
                
                historiales.add(historial);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener todos los historiales: " + e.getMessage());
        }
        
        return historiales;
    }
    
    /**
     * Actualizar un registro de historial existente
     * @param historial Objeto HistorialSolicitud con datos actualizados
     * @return true si se actualizó correctamente, false en caso contrario
     */
    public boolean actualizar(HistorialSolicitud historial) {
        String sql = "UPDATE historial_solicitud SET id_solicitud = ?, accion = ?, fecha_accion = ?, id_usuario_accion = ?, observaciones = ? WHERE id_historial = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, historial.getIdSolicitud());
            ps.setString(2, historial.getAccion());
            ps.setTimestamp(3, historial.getFechaAccion());
            
            // Manejar campos opcionales
            if (historial.getIdUsuarioAccion() != null) {
                ps.setInt(4, historial.getIdUsuarioAccion());
            } else {
                ps.setNull(4, Types.INTEGER);
            }
            
            if (historial.getObservaciones() != null) {
                ps.setString(5, historial.getObservaciones());
            } else {
                ps.setNull(5, Types.LONGVARCHAR);
            }
            
            ps.setInt(6, historial.getIdHistorial());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar historial solicitud: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar un registro de historial por ID
     * PRECAUCIÓN: Esta es una tabla de auditoría, eliminar con cuidado
     * @param idHistorial ID del historial a eliminar
     * @return true si se eliminó correctamente, false en caso contrario
     */
    public boolean eliminar(int idHistorial) {
        String sql = "DELETE FROM historial_solicitud WHERE id_historial = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idHistorial);
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar historial solicitud: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener historial por ID de solicitud
     * @param idSolicitud ID de la solicitud
     * @return Lista de historiales de la solicitud
     */
    public List<HistorialSolicitud> obtenerPorSolicitud(int idSolicitud) {
        List<HistorialSolicitud> historiales = new ArrayList<>();
        String sql = "SELECT id_historial, id_solicitud, accion, fecha_accion, id_usuario_accion, observaciones FROM historial_solicitud WHERE id_solicitud = ? ORDER BY fecha_accion DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idSolicitud);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HistorialSolicitud historial = new HistorialSolicitud();
                    historial.setIdHistorial(rs.getInt("id_historial"));
                    historial.setIdSolicitud(rs.getInt("id_solicitud"));
                    historial.setAccion(rs.getString("accion"));
                    historial.setFechaAccion(rs.getTimestamp("fecha_accion"));
                    
                    // Manejar campos opcionales que pueden ser null
                    Integer idUsuarioAccion = rs.getObject("id_usuario_accion", Integer.class);
                    historial.setIdUsuarioAccion(idUsuarioAccion);
                    
                    historial.setObservaciones(rs.getString("observaciones"));
                    
                    historiales.add(historial);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener historial por solicitud: " + e.getMessage());
        }
        
        return historiales;
    }
    
    /**
     * Obtener historial por ID de usuario
     * @param idUsuario ID del usuario que realizó la acción
     * @return Lista de historiales del usuario
     */
    public List<HistorialSolicitud> obtenerPorUsuario(int idUsuario) {
        List<HistorialSolicitud> historiales = new ArrayList<>();
        String sql = "SELECT id_historial, id_solicitud, accion, fecha_accion, id_usuario_accion, observaciones FROM historial_solicitud WHERE id_usuario_accion = ? ORDER BY fecha_accion DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idUsuario);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HistorialSolicitud historial = new HistorialSolicitud();
                    historial.setIdHistorial(rs.getInt("id_historial"));
                    historial.setIdSolicitud(rs.getInt("id_solicitud"));
                    historial.setAccion(rs.getString("accion"));
                    historial.setFechaAccion(rs.getTimestamp("fecha_accion"));
                    
                    // Manejar campos opcionales que pueden ser null
                    Integer idUsuarioAccion = rs.getObject("id_usuario_accion", Integer.class);
                    historial.setIdUsuarioAccion(idUsuarioAccion);
                    
                    historial.setObservaciones(rs.getString("observaciones"));
                    
                    historiales.add(historial);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener historial por usuario: " + e.getMessage());
        }
        
        return historiales;
    }
}
