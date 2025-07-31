
package Controlador;

import Modelo.DetalleSolicitudPedido;
import ModeloDAO.DetalleSolicitudPedidoDAO;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet para manejar operaciones CRUD de la tabla detalle_solicitud_pedido
 */
@WebServlet(name = "DetalleSolicitudPedidoServlet", urlPatterns = {"/DetalleSolicitudPedidoServlet"})
public class DetalleSolicitudPedidoServlet extends HttpServlet {
    
    private DetalleSolicitudPedidoDAO detalleDAO = new DetalleSolicitudPedidoDAO();
    
    /**
     * Maneja peticiones GET - Listar detalles y mostrar formularios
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
                listarDetalles(request, response);
                break;
            case "mostrar":
                mostrarDetalle(request, response);
                break;
            case "nuevo":
                // Redireccionar a formulario de nuevo detalle
                response.sendRedirect("nuevo_detalle_solicitud.jsp");
                break;
            case "editar":
                editarDetalle(request, response);
                break;
            case "por_solicitud":
                listarPorSolicitud(request, response);
                break;
            case "calcular_total":
                calcularTotalSolicitud(request, response);
                break;
            default:
                listarDetalles(request, response);
                break;
        }
    }
    
    /**
     * Maneja peticiones POST - Crear, actualizar, eliminar y calcular subtotales
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        switch (accion) {
            case "crear":
                crearDetalle(request, response);
                break;
            case "actualizar":
                actualizarDetalle(request, response);
                break;
            case "eliminar":
                eliminarDetalle(request, response);
                break;
            case "calcular_subtotal":
                calcularSubtotal(request, response);
                break;
            default:
                response.sendRedirect("DetalleSolicitudPedidoServlet");
                break;
        }
    }
    
    /**
     * Listar todos los detalles de solicitud de pedido
     */
    private void listarDetalles(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<DetalleSolicitudPedido> detalles = detalleDAO.obtenerTodos();
        request.setAttribute("detalles", detalles);
        
        // Redireccionar a página de listado
        response.sendRedirect("lista_detalles_solicitud.jsp");
    }
    
    /**
     * Listar detalles por solicitud
     */
    private void listarPorSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idSolicitudParam = request.getParameter("id_solicitud");
        
        if (idSolicitudParam != null && !idSolicitudParam.isEmpty()) {
            try {
                int idSolicitud = Integer.parseInt(idSolicitudParam);
                List<DetalleSolicitudPedido> detalles = detalleDAO.obtenerPorSolicitud(idSolicitud);
                request.setAttribute("detalles", detalles);
                request.setAttribute("idSolicitud", idSolicitud);
                
                response.sendRedirect("detalles_solicitud_por_solicitud.jsp");
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleSolicitudPedidoServlet?error=id_solicitud_invalido");
            }
        } else {
            response.sendRedirect("DetalleSolicitudPedidoServlet?error=id_solicitud_requerido");
        }
    }
    
    /**
     * Calcular total de una solicitud
     */
    private void calcularTotalSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idSolicitudParam = request.getParameter("id_solicitud");
        
        if (idSolicitudParam != null && !idSolicitudParam.isEmpty()) {
            try {
                int idSolicitud = Integer.parseInt(idSolicitudParam);
                BigDecimal total = detalleDAO.calcularTotalSolicitud(idSolicitud);
                
                request.setAttribute("totalSolicitud", total);
                request.setAttribute("idSolicitud", idSolicitud);
                
                response.sendRedirect("total_solicitud.jsp");
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleSolicitudPedidoServlet?error=id_solicitud_invalido");
            }
        } else {
            response.sendRedirect("DetalleSolicitudPedidoServlet?error=id_solicitud_requerido");
        }
    }
    
    /**
     * Mostrar un detalle específico
     */
    private void mostrarDetalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idDetalle = Integer.parseInt(idParam);
                DetalleSolicitudPedido detalle = detalleDAO.obtenerPorId(idDetalle);
                
                if (detalle != null) {
                    request.setAttribute("detalle", detalle);
                    response.sendRedirect("detalle_solicitud_pedido.jsp");
                } else {
                    response.sendRedirect("DetalleSolicitudPedidoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleSolicitudPedidoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("DetalleSolicitudPedidoServlet");
        }
    }
    
    /**
     * Preparar formulario de edición
     */
    private void editarDetalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idDetalle = Integer.parseInt(idParam);
                DetalleSolicitudPedido detalle = detalleDAO.obtenerPorId(idDetalle);
                
                if (detalle != null) {
                    request.setAttribute("detalle", detalle);
                    response.sendRedirect("editar_detalle_solicitud.jsp");
                } else {
                    response.sendRedirect("DetalleSolicitudPedidoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleSolicitudPedidoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("DetalleSolicitudPedidoServlet");
        }
    }
    
    /**
     * Crear un nuevo detalle de solicitud de pedido
     */
    private void crearDetalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idSolicitudParam = request.getParameter("id_solicitud");
        String descripcionItem = request.getParameter("descripcion_item");
        String cantidadParam = request.getParameter("cantidad");
        String unidadMedida = request.getParameter("unidad_medida");
        String precioUnitarioEstimadoParam = request.getParameter("precio_unitario_estimado");
        String especificacionesTecnicas = request.getParameter("especificaciones_tecnicas");
        String marcaPreferida = request.getParameter("marca_preferida");
        String precioUnitarioFinalParam = request.getParameter("precio_unitario_final");
        String subtotalParam = request.getParameter("subtotal");
        String observaciones = request.getParameter("observaciones");
        
        // Validar campos principales
        if (idSolicitudParam != null && !idSolicitudParam.isEmpty() &&
            descripcionItem != null && !descripcionItem.trim().isEmpty() &&
            cantidadParam != null && !cantidadParam.isEmpty() &&
            unidadMedida != null && !unidadMedida.trim().isEmpty() &&
            precioUnitarioEstimadoParam != null && !precioUnitarioEstimadoParam.isEmpty()) {
            
            try {
                DetalleSolicitudPedido detalle = new DetalleSolicitudPedido();
                
                // Campos principales
                detalle.setIdSolicitud(Integer.parseInt(idSolicitudParam));
                detalle.setDescripcionItem(descripcionItem.trim());
                detalle.setCantidad(Integer.parseInt(cantidadParam));
                detalle.setUnidadMedida(unidadMedida.trim());
                detalle.setPrecioUnitarioEstimado(new BigDecimal(precioUnitarioEstimadoParam));
                
                // Campos opcionales
                if (especificacionesTecnicas != null && !especificacionesTecnicas.trim().isEmpty()) {
                    detalle.setEspecificacionesTecnicas(especificacionesTecnicas.trim());
                }
                
                if (marcaPreferida != null && !marcaPreferida.trim().isEmpty()) {
                    detalle.setMarcaPreferida(marcaPreferida.trim());
                }
                
                if (precioUnitarioFinalParam != null && !precioUnitarioFinalParam.isEmpty()) {
                    detalle.setPrecioUnitarioFinal(new BigDecimal(precioUnitarioFinalParam));
                }
                
                if (subtotalParam != null && !subtotalParam.isEmpty()) {
                    detalle.setSubtotal(new BigDecimal(subtotalParam));
                }
                
                if (observaciones != null && !observaciones.trim().isEmpty()) {
                    detalle.setObservaciones(observaciones.trim());
                }
                
                boolean creado = detalleDAO.crear(detalle);
                
                if (creado) {
                    response.sendRedirect("DetalleSolicitudPedidoServlet?mensaje=creado_exitoso");
                } else {
                    response.sendRedirect("DetalleSolicitudPedidoServlet?error=error_crear");
                }
                
            } catch (IllegalArgumentException e) {
                response.sendRedirect("DetalleSolicitudPedidoServlet?error=datos_invalidos");
            }
        } else {
            response.sendRedirect("DetalleSolicitudPedidoServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Actualizar un detalle de solicitud de pedido existente
     */
    private void actualizarDetalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_detalle");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idDetalle = Integer.parseInt(idParam);
                DetalleSolicitudPedido detalle = detalleDAO.obtenerPorId(idDetalle);
                
                if (detalle != null) {
                    // Actualizar campos desde parámetros
                    actualizarCamposDetalle(detalle, request);
                    
                    boolean actualizado = detalleDAO.actualizar(detalle);
                    
                    if (actualizado) {
                        response.sendRedirect("DetalleSolicitudPedidoServlet?mensaje=actualizado_exitoso");
                    } else {
                        response.sendRedirect("DetalleSolicitudPedidoServlet?error=error_actualizar");
                    }
                } else {
                    response.sendRedirect("DetalleSolicitudPedidoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleSolicitudPedidoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("DetalleSolicitudPedidoServlet?error=id_requerido");
        }
    }
    
    /**
     * Calcular subtotal de un detalle
     */
    private void calcularSubtotal(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String cantidadParam = request.getParameter("cantidad");
        String precioUnitarioParam = request.getParameter("precio_unitario");
        
        if (cantidadParam != null && precioUnitarioParam != null &&
            !cantidadParam.isEmpty() && !precioUnitarioParam.isEmpty()) {
            
            try {
                int cantidad = Integer.parseInt(cantidadParam);
                BigDecimal precioUnitario = new BigDecimal(precioUnitarioParam);
                BigDecimal subtotal = precioUnitario.multiply(new BigDecimal(cantidad));
                
                request.setAttribute("subtotalCalculado", subtotal);
                request.setAttribute("cantidad", cantidad);
                request.setAttribute("precioUnitario", precioUnitario);
                
                response.sendRedirect("subtotal_calculado.jsp");
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleSolicitudPedidoServlet?error=datos_invalidos_calculo");
            }
        } else {
            response.sendRedirect("DetalleSolicitudPedidoServlet?error=datos_incompletos_calculo");
        }
    }
    
    /**
     * Eliminar un detalle de solicitud de pedido
     */
    private void eliminarDetalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_detalle");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idDetalle = Integer.parseInt(idParam);
                boolean eliminado = detalleDAO.eliminar(idDetalle);
                
                if (eliminado) {
                    response.sendRedirect("DetalleSolicitudPedidoServlet?mensaje=eliminado_exitoso");
                } else {
                    response.sendRedirect("DetalleSolicitudPedidoServlet?error=error_eliminar");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleSolicitudPedidoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("DetalleSolicitudPedidoServlet?error=id_requerido");
        }
    }
    
    /**
     * Método auxiliar para actualizar campos de detalle desde request
     */
    private void actualizarCamposDetalle(DetalleSolicitudPedido detalle, HttpServletRequest request) {
        // Actualizar solo los campos que vienen en el request
        String idSolicitudParam = request.getParameter("id_solicitud");
        if (idSolicitudParam != null && !idSolicitudParam.isEmpty()) {
            try {
                detalle.setIdSolicitud(Integer.parseInt(idSolicitudParam));
            } catch (NumberFormatException e) {
                // Mantener valor actual si hay error
            }
        }
        
        String descripcionItem = request.getParameter("descripcion_item");
        if (descripcionItem != null && !descripcionItem.trim().isEmpty()) {
            detalle.setDescripcionItem(descripcionItem.trim());
        }
        
        String cantidadParam = request.getParameter("cantidad");
        if (cantidadParam != null && !cantidadParam.isEmpty()) {
            try {
                detalle.setCantidad(Integer.parseInt(cantidadParam));
            } catch (NumberFormatException e) {
                // Mantener valor actual si hay error
            }
        }
        
        String unidadMedida = request.getParameter("unidad_medida");
        if (unidadMedida != null && !unidadMedida.trim().isEmpty()) {
            detalle.setUnidadMedida(unidadMedida.trim());
        }
        
        String precioUnitarioEstimadoParam = request.getParameter("precio_unitario_estimado");
        if (precioUnitarioEstimadoParam != null && !precioUnitarioEstimadoParam.isEmpty()) {
            try {
                detalle.setPrecioUnitarioEstimado(new BigDecimal(precioUnitarioEstimadoParam));
            } catch (NumberFormatException e) {
                // Mantener valor actual si hay error
            }
        }
        
        // Campos opcionales
        String especificacionesTecnicas = request.getParameter("especificaciones_tecnicas");
        detalle.setEspecificacionesTecnicas(especificacionesTecnicas != null && !especificacionesTecnicas.trim().isEmpty() ? 
                                           especificacionesTecnicas.trim() : null);
        
        String marcaPreferida = request.getParameter("marca_preferida");
        detalle.setMarcaPreferida(marcaPreferida != null && !marcaPreferida.trim().isEmpty() ? 
                                 marcaPreferida.trim() : null);
        
        String precioUnitarioFinalParam = request.getParameter("precio_unitario_final");
        if (precioUnitarioFinalParam != null && !precioUnitarioFinalParam.isEmpty()) {
            try {
                detalle.setPrecioUnitarioFinal(new BigDecimal(precioUnitarioFinalParam));
            } catch (NumberFormatException e) {
                detalle.setPrecioUnitarioFinal(null);
            }
        } else {
            detalle.setPrecioUnitarioFinal(null);
        }
        
        String subtotalParam = request.getParameter("subtotal");
        if (subtotalParam != null && !subtotalParam.isEmpty()) {
            try {
                detalle.setSubtotal(new BigDecimal(subtotalParam));
            } catch (NumberFormatException e) {
                detalle.setSubtotal(null);
            }
        } else {
            detalle.setSubtotal(null);
        }
        
        String observaciones = request.getParameter("observaciones");
        detalle.setObservaciones(observaciones != null && !observaciones.trim().isEmpty() ? 
                                observaciones.trim() : null);
    }
}
