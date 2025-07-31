
package Modelo;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * JavaBean para la tabla solicitud_pedido (TABLA PRINCIPAL DEL SISTEMA)
 * Representa una solicitud de compra, servicio o mantenimiento
 */
public class SolicitudPedido {
    
    // Campos principales
    private int idSolicitud;
    private String numeroSolicitud;
    private Date fechaSolicitud;
    private int idEmpleadoSolicitante;      // FK a empleado
    private int idEstatus;                  // FK a estatus_solicitud
    private String tipoSolicitud;           // ENUM('COMPRA','SERVICIO','MANTENIMIENTO')
    private String prioridad;               // ENUM('BAJA','MEDIA','ALTA','URGENTE')
    private BigDecimal montoEstimado;       // DECIMAL(10,2)
    
    // Campos opcionales (pueden ser null)
    private String descripcionGeneral;     // Campo opcional
    private String justificacion;          // Campo opcional
    private Date fechaLimite;              // Campo opcional
    private Integer idEmpleadoAutorizador; // Campo opcional - FK a empleado
    private Timestamp fechaAutorizacion;   // Campo opcional
    private String observacionesAutorizacion; // Campo opcional
    private Integer idEmpleadoAprobador;   // Campo opcional - FK a empleado
    private Timestamp fechaAprobacion;     // Campo opcional
    private String observacionesAprobacion; // Campo opcional
    private String numeroOrdenCompra;      // Campo opcional
    private Date fechaOrdenCompra;         // Campo opcional
    private String proveedorSeleccionado;  // Campo opcional
    private BigDecimal montoFinal;         // Campo opcional - DECIMAL(10,2)
    private Date fechaEntregaEstimada;     // Campo opcional
    private Date fechaEntregaReal;         // Campo opcional
    private String observacionesFinales;   // Campo opcional
    private Timestamp fechaCreacion;       // Campo opcional - DEFAULT CURRENT_TIMESTAMP
    private Timestamp fechaActualizacion;  // Campo opcional - DEFAULT CURRENT_TIMESTAMP ON UPDATE
    
    /**
     * Constructor vacío
     */
    public SolicitudPedido() {
    }
    
    /**
     * Constructor con parámetros principales
     * @param numeroSolicitud Número único de la solicitud
     * @param fechaSolicitud Fecha de la solicitud
     * @param idEmpleadoSolicitante ID del empleado solicitante
     * @param idEstatus ID del estatus inicial
     * @param tipoSolicitud Tipo de solicitud (COMPRA, SERVICIO, MANTENIMIENTO)
     * @param prioridad Prioridad (BAJA, MEDIA, ALTA, URGENTE)
     * @param montoEstimado Monto estimado de la solicitud
     */
    public SolicitudPedido(String numeroSolicitud, Date fechaSolicitud, int idEmpleadoSolicitante, 
                          int idEstatus, String tipoSolicitud, String prioridad, BigDecimal montoEstimado) {
        this.numeroSolicitud = numeroSolicitud;
        this.fechaSolicitud = fechaSolicitud;
        this.idEmpleadoSolicitante = idEmpleadoSolicitante;
        this.idEstatus = idEstatus;
        this.tipoSolicitud = tipoSolicitud;
        this.prioridad = prioridad;
        this.montoEstimado = montoEstimado;
    }

    // Getters y Setters
    public int getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(int idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public String getNumeroSolicitud() {
        return numeroSolicitud;
    }

    public void setNumeroSolicitud(String numeroSolicitud) {
        this.numeroSolicitud = numeroSolicitud;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public int getIdEmpleadoSolicitante() {
        return idEmpleadoSolicitante;
    }

    public void setIdEmpleadoSolicitante(int idEmpleadoSolicitante) {
        this.idEmpleadoSolicitante = idEmpleadoSolicitante;
    }

    public int getIdEstatus() {
        return idEstatus;
    }

    public void setIdEstatus(int idEstatus) {
        this.idEstatus = idEstatus;
    }

    public String getTipoSolicitud() {
        return tipoSolicitud;
    }

    public void setTipoSolicitud(String tipoSolicitud) {
        this.tipoSolicitud = tipoSolicitud;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public BigDecimal getMontoEstimado() {
        return montoEstimado;
    }

    public void setMontoEstimado(BigDecimal montoEstimado) {
        this.montoEstimado = montoEstimado;
    }

    public String getDescripcionGeneral() {
        return descripcionGeneral;
    }

    public void setDescripcionGeneral(String descripcionGeneral) {
        this.descripcionGeneral = descripcionGeneral;
    }

    public String getJustificacion() {
        return justificacion;
    }

    public void setJustificacion(String justificacion) {
        this.justificacion = justificacion;
    }

    public Date getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(Date fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public Integer getIdEmpleadoAutorizador() {
        return idEmpleadoAutorizador;
    }

    public void setIdEmpleadoAutorizador(Integer idEmpleadoAutorizador) {
        this.idEmpleadoAutorizador = idEmpleadoAutorizador;
    }

    public Timestamp getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Timestamp fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public String getObservacionesAutorizacion() {
        return observacionesAutorizacion;
    }

    public void setObservacionesAutorizacion(String observacionesAutorizacion) {
        this.observacionesAutorizacion = observacionesAutorizacion;
    }

    public Integer getIdEmpleadoAprobador() {
        return idEmpleadoAprobador;
    }

    public void setIdEmpleadoAprobador(Integer idEmpleadoAprobador) {
        this.idEmpleadoAprobador = idEmpleadoAprobador;
    }

    public Timestamp getFechaAprobacion() {
        return fechaAprobacion;
    }

    public void setFechaAprobacion(Timestamp fechaAprobacion) {
        this.fechaAprobacion = fechaAprobacion;
    }

    public String getObservacionesAprobacion() {
        return observacionesAprobacion;
    }

    public void setObservacionesAprobacion(String observacionesAprobacion) {
        this.observacionesAprobacion = observacionesAprobacion;
    }

    public String getNumeroOrdenCompra() {
        return numeroOrdenCompra;
    }

    public void setNumeroOrdenCompra(String numeroOrdenCompra) {
        this.numeroOrdenCompra = numeroOrdenCompra;
    }

    public Date getFechaOrdenCompra() {
        return fechaOrdenCompra;
    }

    public void setFechaOrdenCompra(Date fechaOrdenCompra) {
        this.fechaOrdenCompra = fechaOrdenCompra;
    }

    public String getProveedorSeleccionado() {
        return proveedorSeleccionado;
    }

    public void setProveedorSeleccionado(String proveedorSeleccionado) {
        this.proveedorSeleccionado = proveedorSeleccionado;
    }

    public BigDecimal getMontoFinal() {
        return montoFinal;
    }

    public void setMontoFinal(BigDecimal montoFinal) {
        this.montoFinal = montoFinal;
    }

    public Date getFechaEntregaEstimada() {
        return fechaEntregaEstimada;
    }

    public void setFechaEntregaEstimada(Date fechaEntregaEstimada) {
        this.fechaEntregaEstimada = fechaEntregaEstimada;
    }

    public Date getFechaEntregaReal() {
        return fechaEntregaReal;
    }

    public void setFechaEntregaReal(Date fechaEntregaReal) {
        this.fechaEntregaReal = fechaEntregaReal;
    }

    public String getObservacionesFinales() {
        return observacionesFinales;
    }

    public void setObservacionesFinales(String observacionesFinales) {
        this.observacionesFinales = observacionesFinales;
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
        return "SolicitudPedido{" +
                "idSolicitud=" + idSolicitud +
                ", numeroSolicitud='" + numeroSolicitud + '\'' +
                ", fechaSolicitud=" + fechaSolicitud +
                ", idEmpleadoSolicitante=" + idEmpleadoSolicitante +
                ", idEstatus=" + idEstatus +
                ", tipoSolicitud='" + tipoSolicitud + '\'' +
                ", prioridad='" + prioridad + '\'' +
                ", montoEstimado=" + montoEstimado +
                ", descripcionGeneral='" + descripcionGeneral + '\'' +
                ", justificacion='" + justificacion + '\'' +
                ", fechaLimite=" + fechaLimite +
                ", montoFinal=" + montoFinal +
                ", fechaCreacion=" + fechaCreacion +
                '}';
    }
}
