
package ModeloDAO;

import Modelo.AuditoriaCambios;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la tabla auditoria_cambios
 * Maneja operaciones CRUD con campos opcionales, ENUM y JSON
 */
public class AuditoriaCambiosDAO {
    
    /**
     * Crear un nuevo registro de auditoría
     * @param auditoria Objeto AuditoriaCambios con datos a insertar
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean crear(AuditoriaCambios auditoria) {
        String sql = "INSERT INTO auditoria_cambios (tabla_afectada, id_registro, accion, id_usuario, fecha_cambio, valores_anteriores, valores_nuevos, ip_usuario, user_agent) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, auditoria.getTablaAfectada());
            ps.setInt(2, auditoria.getIdRegistro());
            ps.setString(3, auditoria.getAccion()); // ENUM manejado como String
            ps.setInt(4, auditoria.getIdUsuario());
            ps.setTimestamp(5, auditoria.getFechaCambio());
            ps.setString(6, auditoria.getValoresAnteriores()); // JSON como String
            
            // Manejar campos opcionales
            if (auditoria.getValoresNuevos() != null) {
                ps.setString(7, auditoria.getValoresNuevos()); // JSON como String
            } else {
                ps.setNull(7, Types.LONGVARCHAR);
            }
            
            if (auditoria.getIpUsuario() != null) {
                ps.setString(8, auditoria.getIpUsuario());
            } else {
                ps.setNull(8, Types.VARCHAR);
            }
            
            if (auditoria.getUserAgent() != null) {
                ps.setString(9, auditoria.getUserAgent());
            } else {
                ps.setNull(9, Types.LONGVARCHAR);
            }
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al crear auditoría cambios: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener auditoría por ID
     * @param idAuditoria ID de la auditoría a buscar
     * @return Objeto AuditoriaCambios o null si no se encuentra
     */
    public AuditoriaCambios obtenerPorId(int idAuditoria) {
        String sql = "SELECT id_auditoria, tabla_afectada, id_registro, accion, id_usuario, fecha_cambio, valores_anteriores, valores_nuevos, ip_usuario, user_agent FROM auditoria_cambios WHERE id_auditoria = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idAuditoria);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    AuditoriaCambios auditoria = new AuditoriaCambios();
                    auditoria.setIdAuditoria(rs.getInt("id_auditoria"));
                    auditoria.setTablaAfectada(rs.getString("tabla_afectada"));
                    auditoria.setIdRegistro(rs.getInt("id_registro"));
                    auditoria.setAccion(rs.getString("accion")); // ENUM como String
                    auditoria.setIdUsuario(rs.getInt("id_usuario"));
                    auditoria.setFechaCambio(rs.getTimestamp("fecha_cambio"));
                    auditoria.setValoresAnteriores(rs.getString("valores_anteriores")); // JSON como String
                    
                    // Manejar campos opcionales que pueden ser null
                    auditoria.setValoresNuevos(rs.getString("valores_nuevos")); // JSON como String
                    auditoria.setIpUsuario(rs.getString("ip_usuario"));
                    auditoria.setUserAgent(rs.getString("user_agent"));
                    
                    return auditoria;
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener auditoría por ID: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Obtener todos los registros de auditoría
     * @return Lista de todas las auditorías
     */
    public List<AuditoriaCambios> obtenerTodos() {
        List<AuditoriaCambios> auditorias = new ArrayList<>();
        String sql = "SELECT id_auditoria, tabla_afectada, id_registro, accion, id_usuario, fecha_cambio, valores_anteriores, valores_nuevos, ip_usuario, user_agent FROM auditoria_cambios ORDER BY fecha_cambio DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                AuditoriaCambios auditoria = new AuditoriaCambios();
                auditoria.setIdAuditoria(rs.getInt("id_auditoria"));
                auditoria.setTablaAfectada(rs.getString("tabla_afectada"));
                auditoria.setIdRegistro(rs.getInt("id_registro"));
                auditoria.setAccion(rs.getString("accion")); // ENUM como String
                auditoria.setIdUsuario(rs.getInt("id_usuario"));
                auditoria.setFechaCambio(rs.getTimestamp("fecha_cambio"));
                auditoria.setValoresAnteriores(rs.getString("valores_anteriores")); // JSON como String
                
                // Manejar campos opcionales que pueden ser null
                auditoria.setValoresNuevos(rs.getString("valores_nuevos")); // JSON como String
                auditoria.setIpUsuario(rs.getString("ip_usuario"));
                auditoria.setUserAgent(rs.getString("user_agent"));
                
                auditorias.add(auditoria);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener todas las auditorías: " + e.getMessage());
        }
        
        return auditorias;
    }
    
    /**
     * Actualizar un registro de auditoría existente
     * @param auditoria Objeto AuditoriaCambios con datos actualizados
     * @return true si se actualizó correctamente, false en caso contrario
     */
    public boolean actualizar(AuditoriaCambios auditoria) {
        String sql = "UPDATE auditoria_cambios SET tabla_afectada = ?, id_registro = ?, accion = ?, id_usuario = ?, fecha_cambio = ?, valores_anteriores = ?, valores_nuevos = ?, ip_usuario = ?, user_agent = ? WHERE id_auditoria = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, auditoria.getTablaAfectada());
            ps.setInt(2, auditoria.getIdRegistro());
            ps.setString(3, auditoria.getAccion()); // ENUM manejado como String
            ps.setInt(4, auditoria.getIdUsuario());
            ps.setTimestamp(5, auditoria.getFechaCambio());
            ps.setString(6, auditoria.getValoresAnteriores()); // JSON como String
            
            // Manejar campos opcionales
            if (auditoria.getValoresNuevos() != null) {
                ps.setString(7, auditoria.getValoresNuevos()); // JSON como String
            } else {
                ps.setNull(7, Types.LONGVARCHAR);
            }
            
            if (auditoria.getIpUsuario() != null) {
                ps.setString(8, auditoria.getIpUsuario());
            } else {
                ps.setNull(8, Types.VARCHAR);
            }
            
            if (auditoria.getUserAgent() != null) {
                ps.setString(9, auditoria.getUserAgent());
            } else {
                ps.setNull(9, Types.LONGVARCHAR);
            }
            
            ps.setInt(10, auditoria.getIdAuditoria());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar auditoría cambios: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar un registro de auditoría por ID
     * PRECAUCIÓN: Esta es una tabla de auditoría, eliminar con extremo cuidado
     * @param idAuditoria ID de la auditoría a eliminar
     * @return true si se eliminó correctamente, false en caso contrario
     */
    public boolean eliminar(int idAuditoria) {
        String sql = "DELETE FROM auditoria_cambios WHERE id_auditoria = ?";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idAuditoria);
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar auditoría cambios: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener auditorías por tabla afectada
     * @param tablaAfectada Nombre de la tabla
     * @return Lista de auditorías de la tabla
     */
    public List<AuditoriaCambios> obtenerPorTabla(String tablaAfectada) {
        List<AuditoriaCambios> auditorias = new ArrayList<>();
        String sql = "SELECT id_auditoria, tabla_afectada, id_registro, accion, id_usuario, fecha_cambio, valores_anteriores, valores_nuevos, ip_usuario, user_agent FROM auditoria_cambios WHERE tabla_afectada = ? ORDER BY fecha_cambio DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, tablaAfectada);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    AuditoriaCambios auditoria = new AuditoriaCambios();
                    auditoria.setIdAuditoria(rs.getInt("id_auditoria"));
                    auditoria.setTablaAfectada(rs.getString("tabla_afectada"));
                    auditoria.setIdRegistro(rs.getInt("id_registro"));
                    auditoria.setAccion(rs.getString("accion")); // ENUM como String
                    auditoria.setIdUsuario(rs.getInt("id_usuario"));
                    auditoria.setFechaCambio(rs.getTimestamp("fecha_cambio"));
                    auditoria.setValoresAnteriores(rs.getString("valores_anteriores")); // JSON como String
                    
                    // Manejar campos opcionales que pueden ser null
                    auditoria.setValoresNuevos(rs.getString("valores_nuevos")); // JSON como String
                    auditoria.setIpUsuario(rs.getString("ip_usuario"));
                    auditoria.setUserAgent(rs.getString("user_agent"));
                    
                    auditorias.add(auditoria);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener auditorías por tabla: " + e.getMessage());
        }
        
        return auditorias;
    }
    
    /**
     * Obtener auditorías por ID de usuario
     * @param idUsuario ID del usuario
     * @return Lista de auditorías del usuario
     */
    public List<AuditoriaCambios> obtenerPorUsuario(int idUsuario) {
        List<AuditoriaCambios> auditorias = new ArrayList<>();
        String sql = "SELECT id_auditoria, tabla_afectada, id_registro, accion, id_usuario, fecha_cambio, valores_anteriores, valores_nuevos, ip_usuario, user_agent FROM auditoria_cambios WHERE id_usuario = ? ORDER BY fecha_cambio DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, idUsuario);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    AuditoriaCambios auditoria = new AuditoriaCambios();
                    auditoria.setIdAuditoria(rs.getInt("id_auditoria"));
                    auditoria.setTablaAfectada(rs.getString("tabla_afectada"));
                    auditoria.setIdRegistro(rs.getInt("id_registro"));
                    auditoria.setAccion(rs.getString("accion")); // ENUM como String
                    auditoria.setIdUsuario(rs.getInt("id_usuario"));
                    auditoria.setFechaCambio(rs.getTimestamp("fecha_cambio"));
                    auditoria.setValoresAnteriores(rs.getString("valores_anteriores")); // JSON como String
                    
                    // Manejar campos opcionales que pueden ser null
                    auditoria.setValoresNuevos(rs.getString("valores_nuevos")); // JSON como String
                    auditoria.setIpUsuario(rs.getString("ip_usuario"));
                    auditoria.setUserAgent(rs.getString("user_agent"));
                    
                    auditorias.add(auditoria);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener auditorías por usuario: " + e.getMessage());
        }
        
        return auditorias;
    }
    
    /**
     * Obtener auditorías por rango de fechas
     * @param fechaInicio Fecha de inicio
     * @param fechaFin Fecha de fin
     * @return Lista de auditorías en el rango de fechas
     */
    public List<AuditoriaCambios> obtenerPorFecha(Timestamp fechaInicio, Timestamp fechaFin) {
        List<AuditoriaCambios> auditorias = new ArrayList<>();
        String sql = "SELECT id_auditoria, tabla_afectada, id_registro, accion, id_usuario, fecha_cambio, valores_anteriores, valores_nuevos, ip_usuario, user_agent FROM auditoria_cambios WHERE fecha_cambio BETWEEN ? AND ? ORDER BY fecha_cambio DESC";
        
        try (Connection cn = new Configuraciones.conexion().conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setTimestamp(1, fechaInicio);
            ps.setTimestamp(2, fechaFin);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    AuditoriaCambios auditoria = new AuditoriaCambios();
                    auditoria.setIdAuditoria(rs.getInt("id_auditoria"));
                    auditoria.setTablaAfectada(rs.getString("tabla_afectada"));
                    auditoria.setIdRegistro(rs.getInt("id_registro"));
                    auditoria.setAccion(rs.getString("accion")); // ENUM como String
                    auditoria.setIdUsuario(rs.getInt("id_usuario"));
                    auditoria.setFechaCambio(rs.getTimestamp("fecha_cambio"));
                    auditoria.setValoresAnteriores(rs.getString("valores_anteriores")); // JSON como String
                    
                    // Manejar campos opcionales que pueden ser null
                    auditoria.setValoresNuevos(rs.getString("valores_nuevos")); // JSON como String
                    auditoria.setIpUsuario(rs.getString("ip_usuario"));
                    auditoria.setUserAgent(rs.getString("user_agent"));
                    
                    auditorias.add(auditoria);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener auditorías por fecha: " + e.getMessage());
        }
        
        return auditorias;
    }
}
