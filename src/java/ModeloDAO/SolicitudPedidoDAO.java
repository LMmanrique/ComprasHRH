
package ModeloDAO;

import Modelo.SolicitudPedido;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la tabla solicitud_pedido (TABLA PRINCIPAL DEL SISTEMA)
 * Maneja operaciones CRUD con campos opcionales y relaciones FK
 */
public class SolicitudPedidoDAO {
    
    /**
     * Crear una nueva solicitud de pedido
     * @param solicitud Objeto SolicitudPedido con datos a insertar
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean crear(SolicitudPedido solicitud) {
        String sql = "INSERT INTO solicitud_pedido (numero_solicitud, fecha_solicitud, id_empleado_solicitante, " +
                    "id_estatus, tipo_solicitud, prioridad, monto_estimado, descripcion_general, justificacion, " +
                    "fecha_limite) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            // Campos principales
            ps.setString(1, solicitud.getNumeroSolicitud());
            ps.setDate(2, solicitud.getFechaSolicitud());
            ps.setInt(3, solicitud.getIdEmpleadoSolicitante());
            ps.setInt(4, solicitud.getIdEstatus());
            ps.setString(5, solicitud.getTipoSolicitud());
            ps.setString(6, solicitud.getPrioridad());
            ps.setBigDecimal(7, solicitud.getMontoEstimado());
            
            // Campos opcionales
            if (solicitud.getDescripcionGeneral() != null) {
                ps.setString(8, solicitud.getDescripcionGeneral());
            } else {
                ps.setNull(8, Types.LONGVARCHAR);
            }
            
            if (solicitud.getJustificacion() != null) {
                ps.setString(9, solicitud.getJustificacion());
            } else {
                ps.setNull(9, Types.LONGVARCHAR);
            }
            
            if (solicitud.getFechaLimite() != null) {
                ps.setDate(10, solicitud.getFechaLimite());
            } else {
                ps.setNull(10, Types.DATE);
            }
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al crear solicitud pedido: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener solicitud de pedido por ID
     * @param idSolicitud ID de la solicitud a buscar
     * @return Objeto SolicitudPedido o null si no se encuentra
     */
    public SolicitudPedido obtenerPorId(int idSolicitud) {
        String sql = "SELECT * FROM solicitud_pedido WHERE id_solicitud = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idSolicitud);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener solicitud pedido por ID: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Obtener todas las solicitudes de pedido
     * @return Lista de todas las solicitudes
     */
    public List<SolicitudPedido> obtenerTodos() {
        List<SolicitudPedido> solicitudes = new ArrayList<>();
        String sql = "SELECT * FROM solicitud_pedido ORDER BY fecha_solicitud DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                solicitudes.add(mapearResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener todas las solicitudes pedido: " + e.getMessage());
        }
        
        return solicitudes;
    }
    
    /**
     * Actualizar una solicitud de pedido existente
     * @param solicitud Objeto SolicitudPedido con datos actualizados
     * @return true si se actualizó correctamente, false en caso contrario
     */
    public boolean actualizar(SolicitudPedido solicitud) {
        String sql = "UPDATE solicitud_pedido SET numero_solicitud = ?, fecha_solicitud = ?, " +
                    "id_empleado_solicitante = ?, id_estatus = ?, tipo_solicitud = ?, prioridad = ?, " +
                    "monto_estimado = ?, descripcion_general = ?, justificacion = ?, fecha_limite = ?, " +
                    "id_empleado_autorizador = ?, fecha_autorizacion = ?, observaciones_autorizacion = ?, " +
                    "id_empleado_aprobador = ?, fecha_aprobacion = ?, observaciones_aprobacion = ?, " +
                    "numero_orden_compra = ?, fecha_orden_compra = ?, proveedor_seleccionado = ?, " +
                    "monto_final = ?, fecha_entrega_estimada = ?, fecha_entrega_real = ?, " +
                    "observaciones_finales = ? WHERE id_solicitud = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            // Campos principales
            ps.setString(1, solicitud.getNumeroSolicitud());
            ps.setDate(2, solicitud.getFechaSolicitud());
            ps.setInt(3, solicitud.getIdEmpleadoSolicitante());
            ps.setInt(4, solicitud.getIdEstatus());
            ps.setString(5, solicitud.getTipoSolicitud());
            ps.setString(6, solicitud.getPrioridad());
            ps.setBigDecimal(7, solicitud.getMontoEstimado());
            
            // Campos opcionales
            setNullableString(ps, 8, solicitud.getDescripcionGeneral());
            setNullableString(ps, 9, solicitud.getJustificacion());
            setNullableDate(ps, 10, solicitud.getFechaLimite());
            setNullableInteger(ps, 11, solicitud.getIdEmpleadoAutorizador());
            setNullableTimestamp(ps, 12, solicitud.getFechaAutorizacion());
            setNullableString(ps, 13, solicitud.getObservacionesAutorizacion());
            setNullableInteger(ps, 14, solicitud.getIdEmpleadoAprobador());
            setNullableTimestamp(ps, 15, solicitud.getFechaAprobacion());
            setNullableString(ps, 16, solicitud.getObservacionesAprobacion());
            setNullableString(ps, 17, solicitud.getNumeroOrdenCompra());
            setNullableDate(ps, 18, solicitud.getFechaOrdenCompra());
            setNullableString(ps, 19, solicitud.getProveedorSeleccionado());
            setNullableBigDecimal(ps, 20, solicitud.getMontoFinal());
            setNullableDate(ps, 21, solicitud.getFechaEntregaEstimada());
            setNullableDate(ps, 22, solicitud.getFechaEntregaReal());
            setNullableString(ps, 23, solicitud.getObservacionesFinales());
            
            ps.setInt(24, solicitud.getIdSolicitud());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar solicitud pedido: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar una solicitud de pedido por ID
     * @param idSolicitud ID de la solicitud a eliminar
     * @return true si se eliminó correctamente, false en caso contrario
     */
    public boolean eliminar(int idSolicitud) {
        String sql = "DELETE FROM solicitud_pedido WHERE id_solicitud = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idSolicitud);
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar solicitud pedido: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener solicitudes por empleado solicitante
     * @param idEmpleado ID del empleado solicitante
     * @return Lista de solicitudes del empleado
     */
    public List<SolicitudPedido> obtenerPorEmpleado(int idEmpleado) {
        List<SolicitudPedido> solicitudes = new ArrayList<>();
        String sql = "SELECT * FROM solicitud_pedido WHERE id_empleado_solicitante = ? ORDER BY fecha_solicitud DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idEmpleado);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    solicitudes.add(mapearResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener solicitudes por empleado: " + e.getMessage());
        }
        
        return solicitudes;
    }
    
    /**
     * Obtener solicitudes por estatus
     * @param idEstatus ID del estatus
     * @return Lista de solicitudes con el estatus especificado
     */
    public List<SolicitudPedido> obtenerPorEstatus(int idEstatus) {
        List<SolicitudPedido> solicitudes = new ArrayList<>();
        String sql = "SELECT * FROM solicitud_pedido WHERE id_estatus = ? ORDER BY fecha_solicitud DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idEstatus);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    solicitudes.add(mapearResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener solicitudes por estatus: " + e.getMessage());
        }
        
        return solicitudes;
    }
    
    /**
     * Obtener solicitud por número de solicitud
     * @param numeroSolicitud Número único de la solicitud
     * @return Objeto SolicitudPedido o null si no se encuentra
     */
    public SolicitudPedido obtenerPorNumero(String numeroSolicitud) {
        String sql = "SELECT * FROM solicitud_pedido WHERE numero_solicitud = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, numeroSolicitud);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener solicitud por número: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Mapear ResultSet a objeto SolicitudPedido
     * @param rs ResultSet con datos de la consulta
     * @return Objeto SolicitudPedido mapeado
     * @throws SQLException Si hay error al acceder a los datos
     */
    private SolicitudPedido mapearResultSet(ResultSet rs) throws SQLException {
        SolicitudPedido solicitud = new SolicitudPedido();
        
        // Campos principales
        solicitud.setIdSolicitud(rs.getInt("id_solicitud"));
        solicitud.setNumeroSolicitud(rs.getString("numero_solicitud"));
        solicitud.setFechaSolicitud(rs.getDate("fecha_solicitud"));
        solicitud.setIdEmpleadoSolicitante(rs.getInt("id_empleado_solicitante"));
        solicitud.setIdEstatus(rs.getInt("id_estatus"));
        solicitud.setTipoSolicitud(rs.getString("tipo_solicitud"));
        solicitud.setPrioridad(rs.getString("prioridad"));
        solicitud.setMontoEstimado(rs.getBigDecimal("monto_estimado"));
        
        // Campos opcionales
        solicitud.setDescripcionGeneral(rs.getString("descripcion_general"));
        solicitud.setJustificacion(rs.getString("justificacion"));
        solicitud.setFechaLimite(rs.getDate("fecha_limite"));
        
        Integer idAutorizador = rs.getObject("id_empleado_autorizador", Integer.class);
        solicitud.setIdEmpleadoAutorizador(idAutorizador);
        
        solicitud.setFechaAutorizacion(rs.getTimestamp("fecha_autorizacion"));
        solicitud.setObservacionesAutorizacion(rs.getString("observaciones_autorizacion"));
        
        Integer idAprobador = rs.getObject("id_empleado_aprobador", Integer.class);
        solicitud.setIdEmpleadoAprobador(idAprobador);
        
        solicitud.setFechaAprobacion(rs.getTimestamp("fecha_aprobacion"));
        solicitud.setObservacionesAprobacion(rs.getString("observaciones_aprobacion"));
        solicitud.setNumeroOrdenCompra(rs.getString("numero_orden_compra"));
        solicitud.setFechaOrdenCompra(rs.getDate("fecha_orden_compra"));
        solicitud.setProveedorSeleccionado(rs.getString("proveedor_seleccionado"));
        solicitud.setMontoFinal(rs.getBigDecimal("monto_final"));
        solicitud.setFechaEntregaEstimada(rs.getDate("fecha_entrega_estimada"));
        solicitud.setFechaEntregaReal(rs.getDate("fecha_entrega_real"));
        solicitud.setObservacionesFinales(rs.getString("observaciones_finales"));
        solicitud.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        solicitud.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
        
        return solicitud;
    }
    
    // Métodos auxiliares para manejar valores null en PreparedStatement
    private void setNullableString(PreparedStatement ps, int index, String value) throws SQLException {
        if (value != null) {
            ps.setString(index, value);
        } else {
            ps.setNull(index, Types.VARCHAR);
        }
    }
    
    private void setNullableInteger(PreparedStatement ps, int index, Integer value) throws SQLException {
        if (value != null) {
            ps.setInt(index, value);
        } else {
            ps.setNull(index, Types.INTEGER);
        }
    }
    
    private void setNullableDate(PreparedStatement ps, int index, Date value) throws SQLException {
        if (value != null) {
            ps.setDate(index, value);
        } else {
            ps.setNull(index, Types.DATE);
        }
    }
    
    private void setNullableTimestamp(PreparedStatement ps, int index, Timestamp value) throws SQLException {
        if (value != null) {
            ps.setTimestamp(index, value);
        } else {
            ps.setNull(index, Types.TIMESTAMP);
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
