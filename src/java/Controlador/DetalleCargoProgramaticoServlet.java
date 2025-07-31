
package Controlador;

import Modelo.DetalleCargoProgramatico;
import ModeloDAO.DetalleCargoProgramaticoDAO;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet para manejar operaciones CRUD de la tabla detalle_cargo_programatico
 */
@WebServlet(name = "DetalleCargoProgramaticoServlet", urlPatterns = {"/DetalleCargoProgramaticoServlet"})
public class DetalleCargoProgramaticoServlet extends HttpServlet {
    
    private DetalleCargoProgramaticoDAO detalleDAO = new DetalleCargoProgramaticoDAO();
    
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
                response.sendRedirect("nuevo_detalle_cargo.jsp");
                break;
            case "editar":
                editarDetalle(request, response);
                break;
            case "por_solicitud":
                listarPorSolicitud(request, response);
                break;
            default:
                listarDetalles(request, response);
                break;
        }
    }
    
    /**
     * Maneja peticiones POST - Crear, actualizar, eliminar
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
            default:
                response.sendRedirect("DetalleCargoProgramaticoServlet");
                break;
        }
    }
    
    /**
     * Listar todos los detalles de cargo programático
     */
    private void listarDetalles(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<DetalleCargoProgramatico> detalles = detalleDAO.obtenerTodos();
        request.setAttribute("detalles", detalles);
        
        // Redireccionar a página de listado
        response.sendRedirect("lista_detalles_cargo.jsp");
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
                List<DetalleCargoProgramatico> detalles = detalleDAO.obtenerPorSolicitud(idSolicitud);
                request.setAttribute("detalles", detalles);
                request.setAttribute("idSolicitud", idSolicitud);
                
                response.sendRedirect("detalles_cargo_por_solicitud.jsp");
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleCargoProgramaticoServlet?error=id_solicitud_invalido");
            }
        } else {
            response.sendRedirect("DetalleCargoProgramaticoServlet?error=id_solicitud_requerido");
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
                DetalleCargoProgramatico detalle = detalleDAO.obtenerPorId(idDetalle);
                
                if (detalle != null) {
                    request.setAttribute("detalle", detalle);
                    response.sendRedirect("detalle_cargo_programatico.jsp");
                } else {
                    response.sendRedirect("DetalleCargoProgramaticoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleCargoProgramaticoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("DetalleCargoProgramaticoServlet");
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
                DetalleCargoProgramatico detalle = detalleDAO.obtenerPorId(idDetalle);
                
                if (detalle != null) {
                    request.setAttribute("detalle", detalle);
                    response.sendRedirect("editar_detalle_cargo.jsp");
                } else {
                    response.sendRedirect("DetalleCargoProgramaticoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleCargoProgramaticoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("DetalleCargoProgramaticoServlet");
        }
    }
    
    /**
     * Crear un nuevo detalle de cargo programático
     */
    private void crearDetalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idSolicitudParam = request.getParameter("id_solicitud");
        String codigoProgramatico = request.getParameter("codigo_programatico");
        String descripcionProgramatica = request.getParameter("descripcion_programatica");
        String centroCosto = request.getParameter("centro_costo");
        String proyecto = request.getParameter("proyecto");
        String actividad = request.getParameter("actividad");
        String montoAsignadoParam = request.getParameter("monto_asignado");
        
        // Validar campos principales
        if (idSolicitudParam != null && !idSolicitudParam.isEmpty() &&
            codigoProgramatico != null && !codigoProgramatico.trim().isEmpty()) {
            
            try {
                DetalleCargoProgramatico detalle = new DetalleCargoProgramatico();
                
                // Campos principales
                detalle.setIdSolicitud(Integer.parseInt(idSolicitudParam));
                detalle.setCodigoProgramatico(codigoProgramatico.trim());
                
                // Campos opcionales
                if (descripcionProgramatica != null && !descripcionProgramatica.trim().isEmpty()) {
                    detalle.setDescripcionProgramatica(descripcionProgramatica.trim());
                }
                
                if (centroCosto != null && !centroCosto.trim().isEmpty()) {
                    detalle.setCentroCosto(centroCosto.trim());
                }
                
                if (proyecto != null && !proyecto.trim().isEmpty()) {
                    detalle.setProyecto(proyecto.trim());
                }
                
                if (actividad != null && !actividad.trim().isEmpty()) {
                    detalle.setActividad(actividad.trim());
                }
                
                if (montoAsignadoParam != null && !montoAsignadoParam.isEmpty()) {
                    detalle.setMontoAsignado(new BigDecimal(montoAsignadoParam));
                }
                
                boolean creado = detalleDAO.crear(detalle);
                
                if (creado) {
                    response.sendRedirect("DetalleCargoProgramaticoServlet?mensaje=creado_exitoso");
                } else {
                    response.sendRedirect("DetalleCargoProgramaticoServlet?error=error_crear");
                }
                
            } catch (IllegalArgumentException e) {
                response.sendRedirect("DetalleCargoProgramaticoServlet?error=datos_invalidos");
            }
        } else {
            response.sendRedirect("DetalleCargoProgramaticoServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Actualizar un detalle de cargo programático existente
     */
    private void actualizarDetalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_detalle_cargo");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idDetalle = Integer.parseInt(idParam);
                DetalleCargoProgramatico detalle = detalleDAO.obtenerPorId(idDetalle);
                
                if (detalle != null) {
                    // Actualizar campos desde parámetros
                    actualizarCamposDetalle(detalle, request);
                    
                    boolean actualizado = detalleDAO.actualizar(detalle);
                    
                    if (actualizado) {
                        response.sendRedirect("DetalleCargoProgramaticoServlet?mensaje=actualizado_exitoso");
                    } else {
                        response.sendRedirect("DetalleCargoProgramaticoServlet?error=error_actualizar");
                    }
                } else {
                    response.sendRedirect("DetalleCargoProgramaticoServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleCargoProgramaticoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("DetalleCargoProgramaticoServlet?error=id_requerido");
        }
    }
    
    /**
     * Eliminar un detalle de cargo programático
     */
    private void eliminarDetalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_detalle_cargo");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idDetalle = Integer.parseInt(idParam);
                boolean eliminado = detalleDAO.eliminar(idDetalle);
                
                if (eliminado) {
                    response.sendRedirect("DetalleCargoProgramaticoServlet?mensaje=eliminado_exitoso");
                } else {
                    response.sendRedirect("DetalleCargoProgramaticoServlet?error=error_eliminar");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("DetalleCargoProgramaticoServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("DetalleCargoProgramaticoServlet?error=id_requerido");
        }
    }
    
    /**
     * Método auxiliar para actualizar campos de detalle desde request
     */
    private void actualizarCamposDetalle(DetalleCargoProgramatico detalle, HttpServletRequest request) {
        // Actualizar solo los campos que vienen en el request
        String idSolicitudParam = request.getParameter("id_solicitud");
        if (idSolicitudParam != null && !idSolicitudParam.isEmpty()) {
            try {
                detalle.setIdSolicitud(Integer.parseInt(idSolicitudParam));
            } catch (NumberFormatException e) {
                // Mantener valor actual si hay error
            }
        }
        
        String codigoProgramatico = request.getParameter("codigo_programatico");
        if (codigoProgramatico != null && !codigoProgramatico.trim().isEmpty()) {
            detalle.setCodigoProgramatico(codigoProgramatico.trim());
        }
        
        // Campos opcionales
        String descripcionProgramatica = request.getParameter("descripcion_programatica");
        detalle.setDescripcionProgramatica(descripcionProgramatica != null && !descripcionProgramatica.trim().isEmpty() ? 
                                          descripcionProgramatica.trim() : null);
        
        String centroCosto = request.getParameter("centro_costo");
        detalle.setCentroCosto(centroCosto != null && !centroCosto.trim().isEmpty() ? 
                              centroCosto.trim() : null);
        
        String proyecto = request.getParameter("proyecto");
        detalle.setProyecto(proyecto != null && !proyecto.trim().isEmpty() ? 
                           proyecto.trim() : null);
        
        String actividad = request.getParameter("actividad");
        detalle.setActividad(actividad != null && !actividad.trim().isEmpty() ? 
                            actividad.trim() : null);
        
        String montoAsignadoParam = request.getParameter("monto_asignado");
        if (montoAsignadoParam != null && !montoAsignadoParam.isEmpty()) {
            try {
                detalle.setMontoAsignado(new BigDecimal(montoAsignadoParam));
            } catch (NumberFormatException e) {
                detalle.setMontoAsignado(null);
            }
        } else {
            detalle.setMontoAsignado(null);
        }
    }
}
