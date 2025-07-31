
package Modelo;

import java.sql.Timestamp;

/**
 * JavaBean para la tabla auditoria_cambios
 * Registro de auditoría de cambios en todas las tablas del sistema
 */
public class AuditoriaCambios {
    // Campos principales (NOT NULL)
    private int idAuditoria;
    private String tablaAfectada;
    private int idRegistro;
    private String accion; // ENUM('INSERT','UPDATE','DELETE') - manejado como String
    private int idUsuario; // FK a usuario
    private Timestamp fechaCambio;
    private String valoresAnteriores; // JSON - manejado como String
    
    // Campos opcionales (pueden ser NULL)
    private String valoresNuevos; // JSON - manejado como String - puede ser null
    private String ipUsuario; // Puede ser null
    private String userAgent; // Puede ser null
    
    // Constructor vacío
    public AuditoriaCambios() {
    }
    
    // Constructor con parámetros principales
    public AuditoriaCambios(String tablaAfectada, int idRegistro, String accion, int idUsuario, 
                           Timestamp fechaCambio, String valoresAnteriores) {
        this.tablaAfectada = tablaAfectada;
        this.idRegistro = idRegistro;
        this.accion = accion;
        this.idUsuario = idUsuario;
        this.fechaCambio = fechaCambio;
        this.valoresAnteriores = valoresAnteriores;
    }
    
    // Constructor completo
    public AuditoriaCambios(int idAuditoria, String tablaAfectada, int idRegistro, String accion,
                           int idUsuario, Timestamp fechaCambio, String valoresAnteriores,
                           String valoresNuevos, String ipUsuario, String userAgent) {
        this.idAuditoria = idAuditoria;
        this.tablaAfectada = tablaAfectada;
        this.idRegistro = idRegistro;
        this.accion = accion;
        this.idUsuario = idUsuario;
        this.fechaCambio = fechaCambio;
        this.valoresAnteriores = valoresAnteriores;
        this.valoresNuevos = valoresNuevos;
        this.ipUsuario = ipUsuario;
        this.userAgent = userAgent;
    }
    
    // Getters y Setters
    public int getIdAuditoria() {
        return idAuditoria;
    }
    
    public void setIdAuditoria(int idAuditoria) {
        this.idAuditoria = idAuditoria;
    }
    
    public String getTablaAfectada() {
        return tablaAfectada;
    }
    
    public void setTablaAfectada(String tablaAfectada) {
        this.tablaAfectada = tablaAfectada;
    }
    
    public int getIdRegistro() {
        return idRegistro;
    }
    
    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }
    
    public String getAccion() {
        return accion;
    }
    
    public void setAccion(String accion) {
        this.accion = accion;
    }
    
    public int getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public Timestamp getFechaCambio() {
        return fechaCambio;
    }
    
    public void setFechaCambio(Timestamp fechaCambio) {
        this.fechaCambio = fechaCambio;
    }
    
    public String getValoresAnteriores() {
        return valoresAnteriores;
    }
    
    public void setValoresAnteriores(String valoresAnteriores) {
        this.valoresAnteriores = valoresAnteriores;
    }
    
    public String getValoresNuevos() { // Puede ser null
        return valoresNuevos;
    }
    
    public void setValoresNuevos(String valoresNuevos) {
        this.valoresNuevos = valoresNuevos;
    }
    
    public String getIpUsuario() { // Puede ser null
        return ipUsuario;
    }
    
    public void setIpUsuario(String ipUsuario) {
        this.ipUsuario = ipUsuario;
    }
    
    public String getUserAgent() { // Puede ser null
        return userAgent;
    }
    
    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
    
    @Override
    public String toString() {
        return "AuditoriaCambios{" +
                "idAuditoria=" + idAuditoria +
                ", tablaAfectada='" + tablaAfectada + '\'' +
                ", idRegistro=" + idRegistro +
                ", accion='" + accion + '\'' +
                ", idUsuario=" + idUsuario +
                ", fechaCambio=" + fechaCambio +
                ", valoresAnteriores='" + valoresAnteriores + '\'' +
                ", valoresNuevos='" + valoresNuevos + '\'' +
                ", ipUsuario='" + ipUsuario + '\'' +
                ", userAgent='" + userAgent + '\'' +
                '}';
    }
}
