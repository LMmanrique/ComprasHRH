
package Modelo;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * JavaBean para la tabla detalle_solicitud_pedido
 * Representa el detalle de items/productos de una solicitud de pedido
 */
public class DetalleSolicitudPedido {
    
    // Campos principales
    private int idDetalle;
    private int idSolicitud;                    // FK a solicitud_pedido
    private String descripcionItem;
    private int cantidad;
    private String unidadMedida;
    private BigDecimal precioUnitarioEstimado;  // DECIMAL(10,2)
    
    // Campos opcionales (pueden ser null)
    private String especificacionesTecnicas;   // Campo opcional
    private String marcaPreferida;             // Campo opcional
    private BigDecimal precioUnitarioFinal;    // Campo opcional - DECIMAL(10,2)
    private BigDecimal subtotal;               // Campo opcional - DECIMAL(10,2)
    private String observaciones;              // Campo opcional
    private Timestamp fechaCreacion;           // Campo opcional - DEFAULT CURRENT_TIMESTAMP
    
    /**
     * Constructor vacío
     */
    public DetalleSolicitudPedido() {
    }
    
    /**
     * Constructor con parámetros principales
     * @param idSolicitud ID de la solicitud de pedido
     * @param descripcionItem Descripción del item
     * @param cantidad Cantidad solicitada
     * @param unidadMedida Unidad de medida
     * @param precioUnitarioEstimado Precio unitario estimado
     */
    public DetalleSolicitudPedido(int idSolicitud, String descripcionItem, int cantidad, 
                                 String unidadMedida, BigDecimal precioUnitarioEstimado) {
        this.idSolicitud = idSolicitud;
        this.descripcionItem = descripcionItem;
        this.cantidad = cantidad;
        this.unidadMedida = unidadMedida;
        this.precioUnitarioEstimado = precioUnitarioEstimado;
    }

    // Getters y Setters
    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(int idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public String getDescripcionItem() {
        return descripcionItem;
    }

    public void setDescripcionItem(String descripcionItem) {
        this.descripcionItem = descripcionItem;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public BigDecimal getPrecioUnitarioEstimado() {
        return precioUnitarioEstimado;
    }

    public void setPrecioUnitarioEstimado(BigDecimal precioUnitarioEstimado) {
        this.precioUnitarioEstimado = precioUnitarioEstimado;
    }

    public String getEspecificacionesTecnicas() {
        return especificacionesTecnicas;
    }

    public void setEspecificacionesTecnicas(String especificacionesTecnicas) {
        this.especificacionesTecnicas = especificacionesTecnicas;
    }

    public String getMarcaPreferida() {
        return marcaPreferida;
    }

    public void setMarcaPreferida(String marcaPreferida) {
        this.marcaPreferida = marcaPreferida;
    }

    public BigDecimal getPrecioUnitarioFinal() {
        return precioUnitarioFinal;
    }

    public void setPrecioUnitarioFinal(BigDecimal precioUnitarioFinal) {
        this.precioUnitarioFinal = precioUnitarioFinal;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return "DetalleSolicitudPedido{" +
                "idDetalle=" + idDetalle +
                ", idSolicitud=" + idSolicitud +
                ", descripcionItem='" + descripcionItem + '\'' +
                ", cantidad=" + cantidad +
                ", unidadMedida='" + unidadMedida + '\'' +
                ", precioUnitarioEstimado=" + precioUnitarioEstimado +
                ", especificacionesTecnicas='" + especificacionesTecnicas + '\'' +
                ", marcaPreferida='" + marcaPreferida + '\'' +
                ", precioUnitarioFinal=" + precioUnitarioFinal +
                ", subtotal=" + subtotal +
                ", observaciones='" + observaciones + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                '}';
    }
}
