
package Modelo;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * JavaBean para la tabla detalle_cargo_programatico
 * Representa el detalle del cargo programático asociado a una solicitud de pedido
 */
public class DetalleCargoProgramatico {
    
    // Campos principales
    private int idDetalleCargo;
    private int idSolicitud;                    // FK a solicitud_pedido
    private String codigoProgramatico;
    
    // Campos opcionales (pueden ser null)
    private String descripcionProgramatica;    // Campo opcional
    private String centroCosto;                // Campo opcional
    private String proyecto;                   // Campo opcional
    private String actividad;                  // Campo opcional
    private BigDecimal montoAsignado;          // Campo opcional - DECIMAL(10,2)
    private Timestamp fechaCreacion;           // Campo opcional - DEFAULT CURRENT_TIMESTAMP
    private Timestamp fechaActualizacion;      // Campo opcional - DEFAULT CURRENT_TIMESTAMP ON UPDATE
    
    /**
     * Constructor vacío
     */
    public DetalleCargoProgramatico() {
    }
    
    /**
     * Constructor con parámetros principales
     * @param idSolicitud ID de la solicitud de pedido
     * @param codigoProgramatico Código programático
     */
    public DetalleCargoProgramatico(int idSolicitud, String codigoProgramatico) {
        this.idSolicitud = idSolicitud;
        this.codigoProgramatico = codigoProgramatico;
    }

    // Getters y Setters
    public int getIdDetalleCargo() {
        return idDetalleCargo;
    }

    public void setIdDetalleCargo(int idDetalleCargo) {
        this.idDetalleCargo = idDetalleCargo;
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(int idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public String getCodigoProgramatico() {
        return codigoProgramatico;
    }

    public void setCodigoProgramatico(String codigoProgramatico) {
        this.codigoProgramatico = codigoProgramatico;
    }

    public String getDescripcionProgramatica() {
        return descripcionProgramatica;
    }

    public void setDescripcionProgramatica(String descripcionProgramatica) {
        this.descripcionProgramatica = descripcionProgramatica;
    }

    public String getCentroCosto() {
        return centroCosto;
    }

    public void setCentroCosto(String centroCosto) {
        this.centroCosto = centroCosto;
    }

    public String getProyecto() {
        return proyecto;
    }

    public void setProyecto(String proyecto) {
        this.proyecto = proyecto;
    }

    public String getActividad() {
        return actividad;
    }

    public void setActividad(String actividad) {
        this.actividad = actividad;
    }

    public BigDecimal getMontoAsignado() {
        return montoAsignado;
    }

    public void setMontoAsignado(BigDecimal montoAsignado) {
        this.montoAsignado = montoAsignado;
    }

    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Timestamp getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Timestamp fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    @Override
    public String toString() {
        return "DetalleCargoProgramatico{" +
                "idDetalleCargo=" + idDetalleCargo +
                ", idSolicitud=" + idSolicitud +
                ", codigoProgramatico='" + codigoProgramatico + '\'' +
                ", descripcionProgramatica='" + descripcionProgramatica + '\'' +
                ", centroCosto='" + centroCosto + '\'' +
                ", proyecto='" + proyecto + '\'' +
                ", actividad='" + actividad + '\'' +
                ", montoAsignado=" + montoAsignado +
                ", fechaCreacion=" + fechaCreacion +
                '}';
    }
}
