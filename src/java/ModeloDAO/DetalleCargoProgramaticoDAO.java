
package ModeloDAO;

import Modelo.DetalleCargoProgramatico;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la tabla detalle_cargo_programatico
 * Maneja operaciones CRUD con campos opcionales y relación FK a solicitud_pedido
 */
public class DetalleCargoProgramaticoDAO {
    
    /**
     * Crear un nuevo detalle de cargo programático
     * @param detalle Objeto DetalleCargoProgramatico con datos a insertar
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean crear(DetalleCargoProgramatico detalle) {
        String sql = "INSERT INTO detalle_cargo_programatico (id_solicitud, codigo_programatico, " +
                    "descripcion_programatica, centro_costo, proyecto, actividad, monto_asignado) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            // Campos principales
            ps.setInt(1, detalle.getIdSolicitud());
            ps.setString(2, detalle.getCodigoProgramatico());
            
            // Campos opcionales
            setNullableString(ps, 3, detalle.getDescripcionProgramatica());
            setNullableString(ps, 4, detalle.getCentroCosto());
            setNullableString(ps, 5, detalle.getProyecto());
            setNullableString(ps, 6, detalle.getActividad());
            setNullableBigDecimal(ps, 7, detalle.getMontoAsignado());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al crear detalle cargo programático: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener detalle de cargo programático por ID
     * @param idDetalleCargo ID del detalle a buscar
     * @return Objeto DetalleCargoProgramatico o null si no se encuentra
     */
    public DetalleCargoProgramatico obtenerPorId(int idDetalleCargo) {
        String sql = "SELECT * FROM detalle_cargo_programatico WHERE id_detalle_cargo = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idDetalleCargo);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener detalle cargo programático por ID: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Obtener todos los detalles de cargo programático
     * @return Lista de todos los detalles
     */
    public List<DetalleCargoProgramatico> obtenerTodos() {
        List<DetalleCargoProgramatico> detalles = new ArrayList<>();
        String sql = "SELECT * FROM detalle_cargo_programatico ORDER BY fecha_creacion DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                detalles.add(mapearResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener todos los detalles cargo programático: " + e.getMessage());
        }
        
        return detalles;
    }
    
    /**
     * Actualizar un detalle de cargo programático existente
     * @param detalle Objeto DetalleCargoProgramatico con datos actualizados
     * @return true si se actualizó correctamente, false en caso contrario
     */
    public boolean actualizar(DetalleCargoProgramatico detalle) {
        String sql = "UPDATE detalle_cargo_programatico SET id_solicitud = ?, codigo_programatico = ?, " +
                    "descripcion_programatica = ?, centro_costo = ?, proyecto = ?, actividad = ?, " +
                    "monto_asignado = ? WHERE id_detalle_cargo = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            // Campos principales
            ps.setInt(1, detalle.getIdSolicitud());
            ps.setString(2, detalle.getCodigoProgramatico());
            
            // Campos opcionales
            setNullableString(ps, 3, detalle.getDescripcionProgramatica());
            setNullableString(ps, 4, detalle.getCentroCosto());
            setNullableString(ps, 5, detalle.getProyecto());
            setNullableString(ps, 6, detalle.getActividad());
            setNullableBigDecimal(ps, 7, detalle.getMontoAsignado());
            
            ps.setInt(8, detalle.getIdDetalleCargo());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar detalle cargo programático: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar un detalle de cargo programático por ID
     * @param idDetalleCargo ID del detalle a eliminar
     * @return true si se eliminó correctamente, false en caso contrario
     */
    public boolean eliminar(int idDetalleCargo) {
        String sql = "DELETE FROM detalle_cargo_programatico WHERE id_detalle_cargo = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idDetalleCargo);
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar detalle cargo programático: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener detalles de cargo programático por solicitud
     * @param idSolicitud ID de la solicitud
     * @return Lista de detalles de la solicitud
     */
    public List<DetalleCargoProgramatico> obtenerPorSolicitud(int idSolicitud) {
        List<DetalleCargoProgramatico> detalles = new ArrayList<>();
        String sql = "SELECT * FROM detalle_cargo_programatico WHERE id_solicitud = ? ORDER BY fecha_creacion ASC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idSolicitud);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    detalles.add(mapearResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener detalles cargo programático por solicitud: " + e.getMessage());
        }
        
        return detalles;
    }
    
    /**
     * Mapear ResultSet a objeto DetalleCargoProgramatico
     * @param rs ResultSet con datos de la consulta
     * @return Objeto DetalleCargoProgramatico mapeado
     * @throws SQLException Si hay error al acceder a los datos
     */
    private DetalleCargoProgramatico mapearResultSet(ResultSet rs) throws SQLException {
        DetalleCargoProgramatico detalle = new DetalleCargoProgramatico();
        
        // Campos principales
        detalle.setIdDetalleCargo(rs.getInt("id_detalle_cargo"));
        detalle.setIdSolicitud(rs.getInt("id_solicitud"));
        detalle.setCodigoProgramatico(rs.getString("codigo_programatico"));
        
        // Campos opcionales
        detalle.setDescripcionProgramatica(rs.getString("descripcion_programatica"));
        detalle.setCentroCosto(rs.getString("centro_costo"));
        detalle.setProyecto(rs.getString("proyecto"));
        detalle.setActividad(rs.getString("actividad"));
        detalle.setMontoAsignado(rs.getBigDecimal("monto_asignado"));
        detalle.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        detalle.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
        
        return detalle;
    }
    
    // Métodos auxiliares para manejar valores null en PreparedStatement
    private void setNullableString(PreparedStatement ps, int index, String value) throws SQLException {
        if (value != null) {
            ps.setString(index, value);
        } else {
            ps.setNull(index, Types.VARCHAR);
        }
    }
    
    private void setNullableBigDecimal(PreparedStatement ps, int index, BigDecimal value) throws SQLException {
        if (value != null) {
            ps.setBigDecimal(index, value);
        } else {
            ps.setNull(index, Types.DECIMAL);
        }
    }
}
