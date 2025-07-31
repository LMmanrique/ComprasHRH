
package Modelo;

import java.sql.Timestamp;

/**
 * JavaBean para la tabla historial_solicitud
 * Registro de acciones realizadas sobre las solicitudes de pedido
 */
public class HistorialSolicitud {
    // Campos principales (NOT NULL)
    private int idHistorial;
    private int idSolicitud; // FK a solicitud_pedido
    private String accion;
    private Timestamp fechaAccion;
    
    // Campos opcionales (pueden ser NULL)
    private Integer idUsuarioAccion; // FK a usuario - puede ser null
    private String observaciones; // Puede ser null
    
    // Constructor vacío
    public HistorialSolicitud() {
    }
    
    // Constructor con parámetros principales
    public HistorialSolicitud(int idSolicitud, String accion, Timestamp fechaAccion) {
        this.idSolicitud = idSolicitud;
        this.accion = accion;
        this.fechaAccion = fechaAccion;
    }
    
    // Constructor completo
    public HistorialSolicitud(int idHistorial, int idSolicitud, String accion, Timestamp fechaAccion,
                             Integer idUsuarioAccion, String observaciones) {
        this.idHistorial = idHistorial;
        this.idSolicitud = idSolicitud;
        this.accion = accion;
        this.fechaAccion = fechaAccion;
        this.idUsuarioAccion = idUsuarioAccion;
        this.observaciones = observaciones;
    }
    
    // Getters y Setters
    public int getIdHistorial() {
        return idHistorial;
    }
    
    public void setIdHistorial(int idHistorial) {
        this.idHistorial = idHistorial;
    }
    
    public int getIdSolicitud() {
        return idSolicitud;
    }
    
    public void setIdSolicitud(int idSolicitud) {
        this.idSolicitud = idSolicitud;
    }
    
    public String getAccion() {
        return accion;
    }
    
    public void setAccion(String accion) {
        this.accion = accion;
    }
    
    public Timestamp getFechaAccion() {
        return fechaAccion;
    }
    
    public void setFechaAccion(Timestamp fechaAccion) {
        this.fechaAccion = fechaAccion;
    }
    
    public Integer getIdUsuarioAccion() { // Puede ser null
        return idUsuarioAccion;
    }
    
    public void setIdUsuarioAccion(Integer idUsuarioAccion) {
        this.idUsuarioAccion = idUsuarioAccion;
    }
    
    public String getObservaciones() { // Puede ser null
        return observaciones;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    @Override
    public String toString() {
        return "HistorialSolicitud{" +
                "idHistorial=" + idHistorial +
                ", idSolicitud=" + idSolicitud +
                ", accion='" + accion + '\'' +
                ", fechaAccion=" + fechaAccion +
                ", idUsuarioAccion=" + idUsuarioAccion +
                ", observaciones='" + observaciones + '\'' +
                '}';
    }
}
