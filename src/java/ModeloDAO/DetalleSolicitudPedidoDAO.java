
package ModeloDAO;

import Modelo.DetalleSolicitudPedido;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la tabla detalle_solicitud_pedido
 * Maneja operaciones CRUD con campos opcionales y relación FK a solicitud_pedido
 */
public class DetalleSolicitudPedidoDAO {
    
    /**
     * Crear un nuevo detalle de solicitud de pedido
     * @param detalle Objeto DetalleSolicitudPedido con datos a insertar
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean crear(DetalleSolicitudPedido detalle) {
        String sql = "INSERT INTO detalle_solicitud_pedido (id_solicitud, descripcion_item, cantidad, " +
                    "unidad_medida, precio_unitario_estimado, especificaciones_tecnicas, marca_preferida, " +
                    "precio_unitario_final, subtotal, observaciones) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            // Campos principales
            ps.setInt(1, detalle.getIdSolicitud());
            ps.setString(2, detalle.getDescripcionItem());
            ps.setInt(3, detalle.getCantidad());
            ps.setString(4, detalle.getUnidadMedida());
            ps.setBigDecimal(5, detalle.getPrecioUnitarioEstimado());
            
            // Campos opcionales
            setNullableString(ps, 6, detalle.getEspecificacionesTecnicas());
            setNullableString(ps, 7, detalle.getMarcaPreferida());
            setNullableBigDecimal(ps, 8, detalle.getPrecioUnitarioFinal());
            setNullableBigDecimal(ps, 9, detalle.getSubtotal());
            setNullableString(ps, 10, detalle.getObservaciones());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al crear detalle solicitud pedido: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener detalle de solicitud de pedido por ID
     * @param idDetalle ID del detalle a buscar
     * @return Objeto DetalleSolicitudPedido o null si no se encuentra
     */
    public DetalleSolicitudPedido obtenerPorId(int idDetalle) {
        String sql = "SELECT * FROM detalle_solicitud_pedido WHERE id_detalle = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idDetalle);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener detalle solicitud pedido por ID: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Obtener todos los detalles de solicitud de pedido
     * @return Lista de todos los detalles
     */
    public List<DetalleSolicitudPedido> obtenerTodos() {
        List<DetalleSolicitudPedido> detalles = new ArrayList<>();
        String sql = "SELECT * FROM detalle_solicitud_pedido ORDER BY fecha_creacion DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                detalles.add(mapearResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener todos los detalles solicitud pedido: " + e.getMessage());
        }
        
        return detalles;
    }
    
    /**
     * Actualizar un detalle de solicitud de pedido existente
     * @param detalle Objeto DetalleSolicitudPedido con datos actualizados
     * @return true si se actualizó correctamente, false en caso contrario
     */
    public boolean actualizar(DetalleSolicitudPedido detalle) {
        String sql = "UPDATE detalle_solicitud_pedido SET id_solicitud = ?, descripcion_item = ?, " +
                    "cantidad = ?, unidad_medida = ?, precio_unitario_estimado = ?, " +
                    "especificaciones_tecnicas = ?, marca_preferida = ?, precio_unitario_final = ?, " +
                    "subtotal = ?, observaciones = ? WHERE id_detalle = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            // Campos principales
            ps.setInt(1, detalle.getIdSolicitud());
            ps.setString(2, detalle.getDescripcionItem());
            ps.setInt(3, detalle.getCantidad());
            ps.setString(4, detalle.getUnidadMedida());
            ps.setBigDecimal(5, detalle.getPrecioUnitarioEstimado());
            
            // Campos opcionales
            setNullableString(ps, 6, detalle.getEspecificacionesTecnicas());
            setNullableString(ps, 7, detalle.getMarcaPreferida());
            setNullableBigDecimal(ps, 8, detalle.getPrecioUnitarioFinal());
            setNullableBigDecimal(ps, 9, detalle.getSubtotal());
            setNullableString(ps, 10, detalle.getObservaciones());
            
            ps.setInt(11, detalle.getIdDetalle());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar detalle solicitud pedido: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar un detalle de solicitud de pedido por ID
     * @param idDetalle ID del detalle a eliminar
     * @return true si se eliminó correctamente, false en caso contrario
     */
    public boolean eliminar(int idDetalle) {
        String sql = "DELETE FROM detalle_solicitud_pedido WHERE id_detalle = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idDetalle);
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar detalle solicitud pedido: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener detalles de solicitud de pedido por solicitud
     * @param idSolicitud ID de la solicitud
     * @return Lista de detalles de la solicitud
     */
    public List<DetalleSolicitudPedido> obtenerPorSolicitud(int idSolicitud) {
        List<DetalleSolicitudPedido> detalles = new ArrayList<>();
        String sql = "SELECT * FROM detalle_solicitud_pedido WHERE id_solicitud = ? ORDER BY fecha_creacion ASC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idSolicitud);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    detalles.add(mapearResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener detalles solicitud pedido por solicitud: " + e.getMessage());
        }
        
        return detalles;
    }
    
    /**
     * Calcular el total de una solicitud sumando todos sus detalles
     * @param idSolicitud ID de la solicitud
     * @return Total calculado o BigDecimal.ZERO si no hay detalles
     */
    public BigDecimal calcularTotalSolicitud(int idSolicitud) {
        String sql = "SELECT SUM(CASE WHEN precio_unitario_final IS NOT NULL THEN " +
                    "precio_unitario_final * cantidad ELSE precio_unitario_estimado * cantidad END) AS total " +
                    "FROM detalle_solicitud_pedido WHERE id_solicitud = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idSolicitud);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    BigDecimal total = rs.getBigDecimal("total");
                    return total != null ? total : BigDecimal.ZERO;
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al calcular total de solicitud: " + e.getMessage());
        }
        
        return BigDecimal.ZERO;
    }
    
    /**
     * Mapear ResultSet a objeto DetalleSolicitudPedido
     * @param rs ResultSet con datos de la consulta
     * @return Objeto DetalleSolicitudPedido mapeado
     * @throws SQLException Si hay error al acceder a los datos
     */
    private DetalleSolicitudPedido mapearResultSet(ResultSet rs) throws SQLException {
        DetalleSolicitudPedido detalle = new DetalleSolicitudPedido();
        
        // Campos principales
        detalle.setIdDetalle(rs.getInt("id_detalle"));
        detalle.setIdSolicitud(rs.getInt("id_solicitud"));
        detalle.setDescripcionItem(rs.getString("descripcion_item"));
        detalle.setCantidad(rs.getInt("cantidad"));
        detalle.setUnidadMedida(rs.getString("unidad_medida"));
        detalle.setPrecioUnitarioEstimado(rs.getBigDecimal("precio_unitario_estimado"));
        
        // Campos opcionales
        detalle.setEspecificacionesTecnicas(rs.getString("especificaciones_tecnicas"));
        detalle.setMarcaPreferida(rs.getString("marca_preferida"));
        detalle.setPrecioUnitarioFinal(rs.getBigDecimal("precio_unitario_final"));
        detalle.setSubtotal(rs.getBigDecimal("subtotal"));
        detalle.setObservaciones(rs.getString("observaciones"));
        detalle.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        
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
