
package Modelo;

import java.sql.Timestamp;

/**
 * JavaBean para la tabla estatus_solicitud
 * Representa los diferentes estados que puede tener una solicitud de pedido
 */
public class EstatusSolicitud {
    
    // Campos principales
    private int idEstatus;
    private String nombreEstatus;
    
    // Campos opcionales (pueden ser null)
    private String descripcion;        // Campo opcional
    private String color;              // Campo opcional - código hexadecimal de color
    private Boolean activo;            // Campo opcional - por defecto 1 en BD
    
    /**
     * Constructor vacío
     */
    public EstatusSolicitud() {
    }
    
    /**
     * Constructor con parámetros principales
     * @param nombreEstatus Nombre del estatus (requerido)
     */
    public EstatusSolicitud(String nombreEstatus) {
        this.nombreEstatus = nombreEstatus;
    }
    
    /**
     * Constructor completo
     * @param idEstatus ID del estatus
     * @param nombreEstatus Nombre del estatus
     * @param descripcion Descripción del estatus (opcional)
     * @param color Color hexadecimal (opcional)
     * @param activo Estado activo/inactivo (opcional)
     */
    public EstatusSolicitud(int idEstatus, String nombreEstatus, String descripcion, String color, Boolean activo) {
        this.idEstatus = idEstatus;
        this.nombreEstatus = nombreEstatus;
        this.descripcion = descripcion;
        this.color = color;
        this.activo = activo;
    }

    // Getters y Setters
    public int getIdEstatus() {
        return idEstatus;
    }

    public void setIdEstatus(int idEstatus) {
        this.idEstatus = idEstatus;
    }

    public String getNombreEstatus() {
        return nombreEstatus;
    }

    public void setNombreEstatus(String nombreEstatus) {
        this.nombreEstatus = nombreEstatus;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "EstatusSolicitud{" +
                "idEstatus=" + idEstatus +
                ", nombreEstatus='" + nombreEstatus + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", color='" + color + '\'' +
                ", activo=" + activo +
                '}';
    }
}
