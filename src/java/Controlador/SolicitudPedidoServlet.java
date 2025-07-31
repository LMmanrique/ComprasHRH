
package Controlador;

import Modelo.SolicitudPedido;
import ModeloDAO.SolicitudPedidoDAO;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet para manejar operaciones CRUD de la tabla solicitud_pedido (TABLA PRINCIPAL)
 */
@WebServlet(name = "SolicitudPedidoServlet", urlPatterns = {"/SolicitudPedidoServlet"})
public class SolicitudPedidoServlet extends HttpServlet {
    
    private SolicitudPedidoDAO solicitudDAO = new SolicitudPedidoDAO();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    
    /**
     * Maneja peticiones GET - Listar solicitudes y mostrar formularios
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        if (accion == null) {
            accion = "listar";
        }
        
        switch (accion) {
            case "listar":
                listarSolicitudes(request, response);
                break;
            case "mostrar":
                mostrarSolicitud(request, response);
                break;
            case "nuevo":
                // Redireccionar a formulario de nueva solicitud
                response.sendRedirect("nueva_solicitud.jsp");
                break;
            case "editar":
                editarSolicitud(request, response);
                break;
            case "por_empleado":
                listarPorEmpleado(request, response);
                break;
            case "por_estatus":
                listarPorEstatus(request, response);
                break;
            case "buscar_numero":
                buscarPorNumero(request, response);
                break;
            default:
                listarSolicitudes(request, response);
                break;
        }
    }
    
    /**
     * Maneja peticiones POST - Crear, actualizar, eliminar y acciones especiales
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        switch (accion) {
            case "crear":
                crearSolicitud(request, response);
                break;
            case "actualizar":
                actualizarSolicitud(request, response);
                break;
            case "eliminar":
                eliminarSolicitud(request, response);
                break;
            case "autorizar":
                autorizarSolicitud(request, response);
                break;
            case "aprobar":
                aprobarSolicitud(request, response);
                break;
            case "finalizar":
                finalizarSolicitud(request, response);
                break;
            default:
                response.sendRedirect("SolicitudPedidoServlet");
                break;
        }
    }
    
    /**
     * Listar todas las solicitudes de pedido
     */
    private void listarSolicitudes(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<SolicitudPedido> solicitudes = solicitudDAO.obtenerTodos();
        request.setAttribute("solicitudes", solicitudes);
        
        // Redireccionar a página de listado
        response.sendRedirect("lista_solicitudes.jsp");
    }
    
    /**
     * Listar solicitudes por empleado
     */
    private void listarPorEmpleado(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idEmpleadoParam = request.getParameter("id_empleado");
        
        if (idEmpleadoParam != null && !idEmpleadoParam.isEmpty()) {
            try {
                int idEmpleado = Integer.parseInt(idEmpleadoParam);
                List<SolicitudPedido> solicitudes = solicitudDAO.obtenerPorEmpleado(idEmpleado);
                request.setAttribute("solicitudes", solicitudes);
                request.setAttribute("idEmpleado", idEmpleado);
                
                response.sendRedirect("solicitudes_por_empleado.jsp");
                
            } catch (NumberFormatException e) {
                response.sendRedirect("SolicitudPedidoServlet?error=id_empleado_invalido");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet?error=id_empleado_requerido");
        }
    }
    
    /**
     * Listar solicitudes por estatus
     */
    private void listarPorEstatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idEstatusParam = request.getParameter("id_estatus");
        
        if (idEstatusParam != null && !idEstatusParam.isEmpty()) {
            try {
                int idEstatus = Integer.parseInt(idEstatusParam);
                List<SolicitudPedido> solicitudes = solicitudDAO.obtenerPorEstatus(idEstatus);
                request.setAttribute("solicitudes", solicitudes);
                request.setAttribute("idEstatus", idEstatus);
                
                response.sendRedirect("solicitudes_por_estatus.jsp");
                
            } catch (NumberFormatException e) {
                response.sendRedirect("SolicitudPedidoServlet?error=id_estatus_invalido");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet?error=id_estatus_requerido");
        }
    }
    
    /**
     * Buscar solicitud por número
     */
    private void buscarPorNumero(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String numeroSolicitud = request.getParameter("numero_solicitud");
        
        if (numeroSolicitud != null && !numeroSolicitud.trim().isEmpty()) {
            SolicitudPedido solicitud = solicitudDAO.obtenerPorNumero(numeroSolicitud.trim());
            
            if (solicitud != null) {
                request.setAttribute("solicitud", solicitud);
                response.sendRedirect("detalle_solicitud.jsp");
            } else {
                response.sendRedirect("SolicitudPedidoServlet?error=solicitud_no_encontrada");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet?error=numero_requerido");
        }
    }
    
    /**
     * Mostrar una solicitud específica
     */
    private void mostrarSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idSolicitud = Integer.parseInt(idParam);
                SolicitudPedido solicitud = solicitudDAO.obtenerPorId(idSolicitud);
                
                if (solicitud != null) {
                    request.setAttribute("solicitud", solicitud);
                    response.sendRedirect("detalle_solicitud.jsp");
                } else {
                    response.sendRedirect("SolicitudPedidoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("SolicitudPedidoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet");
        }
    }
    
    /**
     * Preparar formulario de edición
     */
    private void editarSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idSolicitud = Integer.parseInt(idParam);
                SolicitudPedido solicitud = solicitudDAO.obtenerPorId(idSolicitud);
                
                if (solicitud != null) {
                    request.setAttribute("solicitud", solicitud);
                    response.sendRedirect("editar_solicitud.jsp");
                } else {
                    response.sendRedirect("SolicitudPedidoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("SolicitudPedidoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet");
        }
    }
    
    /**
     * Crear una nueva solicitud de pedido
     */
    private void crearSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String numeroSolicitud = request.getParameter("numero_solicitud");
        String fechaSolicitudParam = request.getParameter("fecha_solicitud");
        String idEmpleadoSolicitanteParam = request.getParameter("id_empleado_solicitante");
        String idEstatusParam = request.getParameter("id_estatus");
        String tipoSolicitud = request.getParameter("tipo_solicitud");
        String prioridad = request.getParameter("prioridad");
        String montoEstimadoParam = request.getParameter("monto_estimado");
        String descripcionGeneral = request.getParameter("descripcion_general");
        String justificacion = request.getParameter("justificacion");
        String fechaLimiteParam = request.getParameter("fecha_limite");
        
        // Validar campos principales
        if (numeroSolicitud != null && !numeroSolicitud.trim().isEmpty() &&
            fechaSolicitudParam != null && !fechaSolicitudParam.isEmpty() &&
            idEmpleadoSolicitanteParam != null && !idEmpleadoSolicitanteParam.isEmpty() &&
            idEstatusParam != null && !idEstatusParam.isEmpty() &&
            tipoSolicitud != null && !tipoSolicitud.isEmpty() &&
            prioridad != null && !prioridad.isEmpty() &&
            montoEstimadoParam != null && !montoEstimadoParam.isEmpty()) {
            
            try {
                SolicitudPedido solicitud = new SolicitudPedido();
                
                // Campos principales
                solicitud.setNumeroSolicitud(numeroSolicitud.trim());
                solicitud.setFechaSolicitud(Date.valueOf(fechaSolicitudParam));
                solicitud.setIdEmpleadoSolicitante(Integer.parseInt(idEmpleadoSolicitanteParam));
                solicitud.setIdEstatus(Integer.parseInt(idEstatusParam));
                solicitud.setTipoSolicitud(tipoSolicitud);
                solicitud.setPrioridad(prioridad);
                solicitud.setMontoEstimado(new BigDecimal(montoEstimadoParam));
                
                // Campos opcionales
                if (descripcionGeneral != null && !descripcionGeneral.trim().isEmpty()) {
                    solicitud.setDescripcionGeneral(descripcionGeneral.trim());
                }
                
                if (justificacion != null && !justificacion.trim().isEmpty()) {
                    solicitud.setJustificacion(justificacion.trim());
                }
                
                if (fechaLimiteParam != null && !fechaLimiteParam.isEmpty()) {
                    solicitud.setFechaLimite(Date.valueOf(fechaLimiteParam));
                }
                
                boolean creado = solicitudDAO.crear(solicitud);
                
                if (creado) {
                    response.sendRedirect("SolicitudPedidoServlet?mensaje=creado_exitoso");
                } else {
                    response.sendRedirect("SolicitudPedidoServlet?error=error_crear");
                }
                
            } catch (IllegalArgumentException e) {
                response.sendRedirect("SolicitudPedidoServlet?error=datos_invalidos");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Actualizar una solicitud de pedido existente
     */
    private void actualizarSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_solicitud");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idSolicitud = Integer.parseInt(idParam);
                SolicitudPedido solicitud = solicitudDAO.obtenerPorId(idSolicitud);
                
                if (solicitud != null) {
                    // Actualizar campos desde parámetros
                    actualizarCamposSolicitud(solicitud, request);
                    
                    boolean actualizado = solicitudDAO.actualizar(solicitud);
                    
                    if (actualizado) {
                        response.sendRedirect("SolicitudPedidoServlet?mensaje=actualizado_exitoso");
                    } else {
                        response.sendRedirect("SolicitudPedidoServlet?error=error_actualizar");
                    }
                } else {
                    response.sendRedirect("SolicitudPedidoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("SolicitudPedidoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet?error=id_requerido");
        }
    }
    
    /**
     * Autorizar una solicitud de pedido
     */
    private void autorizarSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_solicitud");
        String idAutorizadorParam = request.getParameter("id_empleado_autorizador");
        String observaciones = request.getParameter("observaciones_autorizacion");
        
        if (idParam != null && idAutorizadorParam != null) {
            try {
                int idSolicitud = Integer.parseInt(idParam);
                int idAutorizador = Integer.parseInt(idAutorizadorParam);
                
                SolicitudPedido solicitud = solicitudDAO.obtenerPorId(idSolicitud);
                
                if (solicitud != null) {
                    solicitud.setIdEmpleadoAutorizador(idAutorizador);
                    solicitud.setFechaAutorizacion(new Timestamp(System.currentTimeMillis()));
                    
                    if (observaciones != null && !observaciones.trim().isEmpty()) {
                        solicitud.setObservacionesAutorizacion(observaciones.trim());
                    }
                    
                    boolean actualizado = solicitudDAO.actualizar(solicitud);
                    
                    if (actualizado) {
                        response.sendRedirect("SolicitudPedidoServlet?mensaje=autorizado_exitoso");
                    } else {
                        response.sendRedirect("SolicitudPedidoServlet?error=error_autorizar");
                    }
                } else {
                    response.sendRedirect("SolicitudPedidoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("SolicitudPedidoServlet?error=datos_invalidos");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Aprobar una solicitud de pedido
     */
    private void aprobarSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_solicitud");
        String idAprobadorParam = request.getParameter("id_empleado_aprobador");
        String observaciones = request.getParameter("observaciones_aprobacion");
        
        if (idParam != null && idAprobadorParam != null) {
            try {
                int idSolicitud = Integer.parseInt(idParam);
                int idAprobador = Integer.parseInt(idAprobadorParam);
                
                SolicitudPedido solicitud = solicitudDAO.obtenerPorId(idSolicitud);
                
                if (solicitud != null) {
                    solicitud.setIdEmpleadoAprobador(idAprobador);
                    solicitud.setFechaAprobacion(new Timestamp(System.currentTimeMillis()));
                    
                    if (observaciones != null && !observaciones.trim().isEmpty()) {
                        solicitud.setObservacionesAprobacion(observaciones.trim());
                    }
                    
                    boolean actualizado = solicitudDAO.actualizar(solicitud);
                    
                    if (actualizado) {
                        response.sendRedirect("SolicitudPedidoServlet?mensaje=aprobado_exitoso");
                    } else {
                        response.sendRedirect("SolicitudPedidoServlet?error=error_aprobar");
                    }
                } else {
                    response.sendRedirect("SolicitudPedidoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("SolicitudPedidoServlet?error=datos_invalidos");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Finalizar una solicitud con datos de entrega
     */
    private void finalizarSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_solicitud");
        String numeroOrdenCompra = request.getParameter("numero_orden_compra");
        String fechaOrdenCompraParam = request.getParameter("fecha_orden_compra");
        String proveedorSeleccionado = request.getParameter("proveedor_seleccionado");
        String montoFinalParam = request.getParameter("monto_final");
        String fechaEntregaRealParam = request.getParameter("fecha_entrega_real");
        String observacionesFinales = request.getParameter("observaciones_finales");
        
        if (idParam != null) {
            try {
                int idSolicitud = Integer.parseInt(idParam);
                SolicitudPedido solicitud = solicitudDAO.obtenerPorId(idSolicitud);
                
                if (solicitud != null) {
                    // Actualizar campos de finalización
                    if (numeroOrdenCompra != null && !numeroOrdenCompra.trim().isEmpty()) {
                        solicitud.setNumeroOrdenCompra(numeroOrdenCompra.trim());
                    }
                    
                    if (fechaOrdenCompraParam != null && !fechaOrdenCompraParam.isEmpty()) {
                        solicitud.setFechaOrdenCompra(Date.valueOf(fechaOrdenCompraParam));
                    }
                    
                    if (proveedorSeleccionado != null && !proveedorSeleccionado.trim().isEmpty()) {
                        solicitud.setProveedorSeleccionado(proveedorSeleccionado.trim());
                    }
                    
                    if (montoFinalParam != null && !montoFinalParam.isEmpty()) {
                        solicitud.setMontoFinal(new BigDecimal(montoFinalParam));
                    }
                    
                    if (fechaEntregaRealParam != null && !fechaEntregaRealParam.isEmpty()) {
                        solicitud.setFechaEntregaReal(Date.valueOf(fechaEntregaRealParam));
                    }
                    
                    if (observacionesFinales != null && !observacionesFinales.trim().isEmpty()) {
                        solicitud.setObservacionesFinales(observacionesFinales.trim());
                    }
                    
                    boolean actualizado = solicitudDAO.actualizar(solicitud);
                    
                    if (actualizado) {
                        response.sendRedirect("SolicitudPedidoServlet?mensaje=finalizado_exitoso");
                    } else {
                        response.sendRedirect("SolicitudPedidoServlet?error=error_finalizar");
                    }
                } else {
                    response.sendRedirect("SolicitudPedidoServlet?error=no_encontrado");
                }
                
            } catch (IllegalArgumentException e) {
                response.sendRedirect("SolicitudPedidoServlet?error=datos_invalidos");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet?error=id_requerido");
        }
    }
    
    /**
     * Eliminar una solicitud de pedido
     */
    private void eliminarSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_solicitud");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idSolicitud = Integer.parseInt(idParam);
                boolean eliminado = solicitudDAO.eliminar(idSolicitud);
                
                if (eliminado) {
                    response.sendRedirect("SolicitudPedidoServlet?mensaje=eliminado_exitoso");
                } else {
                    response.sendRedirect("SolicitudPedidoServlet?error=error_eliminar");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("SolicitudPedidoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("SolicitudPedidoServlet?error=id_requerido");
        }
    }
    
    /**
     * Método auxiliar para actualizar campos de solicitud desde request
     */
    private void actualizarCamposSolicitud(SolicitudPedido solicitud, HttpServletRequest request) {
        // Actualizar solo los campos que vienen en el request
        String numeroSolicitud = request.getParameter("numero_solicitud");
        if (numeroSolicitud != null && !numeroSolicitud.trim().isEmpty()) {
            solicitud.setNumeroSolicitud(numeroSolicitud.trim());
        }
        
        String fechaSolicitudParam = request.getParameter("fecha_solicitud");
        if (fechaSolicitudParam != null && !fechaSolicitudParam.isEmpty()) {
            try {
                solicitud.setFechaSolicitud(Date.valueOf(fechaSolicitudParam));
            } catch (IllegalArgumentException e) {
                // Mantener fecha actual si hay error
            }
        }
        
        String tipoSolicitud = request.getParameter("tipo_solicitud");
        if (tipoSolicitud != null && !tipoSolicitud.isEmpty()) {
            solicitud.setTipoSolicitud(tipoSolicitud);
        }
        
        String prioridad = request.getParameter("prioridad");
        if (prioridad != null && !prioridad.isEmpty()) {
            solicitud.setPrioridad(prioridad);
        }
        
        String montoEstimadoParam = request.getParameter("monto_estimado");
        if (montoEstimadoParam != null && !montoEstimadoParam.isEmpty()) {
            try {
                solicitud.setMontoEstimado(new BigDecimal(montoEstimadoParam));
            } catch (NumberFormatException e) {
                // Mantener monto actual si hay error
            }
        }
        
        // Campos opcionales
        String descripcionGeneral = request.getParameter("descripcion_general");
        solicitud.setDescripcionGeneral(descripcionGeneral != null && !descripcionGeneral.trim().isEmpty() ? 
                                       descripcionGeneral.trim() : null);
        
        String justificacion = request.getParameter("justificacion");
        solicitud.setJustificacion(justificacion != null && !justificacion.trim().isEmpty() ? 
                                  justificacion.trim() : null);
        
        String fechaLimiteParam = request.getParameter("fecha_limite");
        if (fechaLimiteParam != null && !fechaLimiteParam.isEmpty()) {
            try {
                solicitud.setFechaLimite(Date.valueOf(fechaLimiteParam));
            } catch (IllegalArgumentException e) {
                solicitud.setFechaLimite(null);
            }
        } else {
            solicitud.setFechaLimite(null);
        }
    }
}
