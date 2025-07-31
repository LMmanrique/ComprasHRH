
package Controlador;

import Modelo.HistorialSolicitud;
import ModeloDAO.HistorialSolicitudDAO;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet para manejar operaciones CRUD de la tabla historial_solicitud
 * Tabla de auditoría - manejar eliminaciones con precaución
 */
@WebServlet(name = "HistorialSolicitudServlet", urlPatterns = {"/HistorialSolicitudServlet"})
public class HistorialSolicitudServlet extends HttpServlet {
    
    private HistorialSolicitudDAO historialDAO = new HistorialSolicitudDAO();
    
    /**
     * Maneja peticiones GET - Listar historiales y mostrar formularios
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
                listarHistoriales(request, response);
                break;
            case "mostrar":
                mostrarHistorial(request, response);
                break;
            case "nuevo":
                // Redireccionar a formulario de nuevo historial
                response.sendRedirect("nuevo_historial.jsp");
                break;
            case "editar":
                editarHistorial(request, response);
                break;
            case "porSolicitud":
                listarPorSolicitud(request, response);
                break;
            case "porUsuario":
                listarPorUsuario(request, response);
                break;
            default:
                listarHistoriales(request, response);
                break;
        }
    }
    
    /**
     * Maneja peticiones POST - Crear, actualizar y eliminar historiales
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        switch (accion) {
            case "crear":
                crearHistorial(request, response);
                break;
            case "actualizar":
                actualizarHistorial(request, response);
                break;
            case "eliminar":
                eliminarHistorial(request, response);
                break;
            default:
                response.sendRedirect("HistorialSolicitudServlet");
                break;
        }
    }
    
    /**
     * Listar todos los historiales
     */
    private void listarHistoriales(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<HistorialSolicitud> historiales = historialDAO.obtenerTodos();
        request.setAttribute("historiales", historiales);
        
        // Redireccionar a página de listado
        response.sendRedirect("lista_historiales.jsp");
    }
    
    /**
     * Mostrar un historial específico
     */
    private void mostrarHistorial(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idHistorial = Integer.parseInt(idParam);
                HistorialSolicitud historial = historialDAO.obtenerPorId(idHistorial);
                
                if (historial != null) {
                    request.setAttribute("historial", historial);
                    response.sendRedirect("detalle_historial.jsp");
                } else {
                    response.sendRedirect("HistorialSolicitudServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("HistorialSolicitudServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("HistorialSolicitudServlet");
        }
    }
    
    /**
     * Preparar formulario de edición
     */
    private void editarHistorial(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idHistorial = Integer.parseInt(idParam);
                HistorialSolicitud historial = historialDAO.obtenerPorId(idHistorial);
                
                if (historial != null) {
                    request.setAttribute("historial", historial);
                    response.sendRedirect("editar_historial.jsp");
                } else {
                    response.sendRedirect("HistorialSolicitudServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("HistorialSolicitudServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("HistorialSolicitudServlet");
        }
    }
    
    /**
     * Listar historiales por solicitud
     */
    private void listarPorSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idSolicitudParam = request.getParameter("idSolicitud");
        
        if (idSolicitudParam != null && !idSolicitudParam.isEmpty()) {
            try {
                int idSolicitud = Integer.parseInt(idSolicitudParam);
                List<HistorialSolicitud> historiales = historialDAO.obtenerPorSolicitud(idSolicitud);
                request.setAttribute("historiales", historiales);
                request.setAttribute("filtro", "solicitud");
                request.setAttribute("valorFiltro", idSolicitud);
                
                response.sendRedirect("lista_historiales.jsp");
                
            } catch (NumberFormatException e) {
                response.sendRedirect("HistorialSolicitudServlet?error=id_solicitud_invalido");
            }
        } else {
            response.sendRedirect("HistorialSolicitudServlet");
        }
    }
    
    /**
     * Listar historiales por usuario
     */
    private void listarPorUsuario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idUsuarioParam = request.getParameter("idUsuario");
        
        if (idUsuarioParam != null && !idUsuarioParam.isEmpty()) {
            try {
                int idUsuario = Integer.parseInt(idUsuarioParam);
                List<HistorialSolicitud> historiales = historialDAO.obtenerPorUsuario(idUsuario);
                request.setAttribute("historiales", historiales);
                request.setAttribute("filtro", "usuario");
                request.setAttribute("valorFiltro", idUsuario);
                
                response.sendRedirect("lista_historiales.jsp");
                
            } catch (NumberFormatException e) {
                response.sendRedirect("HistorialSolicitudServlet?error=id_usuario_invalido");
            }
        } else {
            response.sendRedirect("HistorialSolicitudServlet");
        }
    }
    
    /**
     * Crear un nuevo historial
     */
    private void crearHistorial(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idSolicitudParam = request.getParameter("idSolicitud");
        String accion = request.getParameter("accionHistorial");
        String fechaAccionParam = request.getParameter("fechaAccion");
        String idUsuarioAccionParam = request.getParameter("idUsuarioAccion");
        String observaciones = request.getParameter("observaciones");
        
        if (idSolicitudParam != null && accion != null && !accion.trim().isEmpty() && fechaAccionParam != null) {
            try {
                int idSolicitud = Integer.parseInt(idSolicitudParam);
                Timestamp fechaAccion = Timestamp.valueOf(fechaAccionParam);
                
                HistorialSolicitud historial = new HistorialSolicitud();
                historial.setIdSolicitud(idSolicitud);
                historial.setAccion(accion.trim());
                historial.setFechaAccion(fechaAccion);
                
                // Manejar campos opcionales
                if (idUsuarioAccionParam != null && !idUsuarioAccionParam.isEmpty()) {
                    try {
                        historial.setIdUsuarioAccion(Integer.parseInt(idUsuarioAccionParam));
                    } catch (NumberFormatException e) {
                        historial.setIdUsuarioAccion(null); // Campo opcional puede ser null
                    }
                }
                
                if (observaciones != null && !observaciones.trim().isEmpty()) {
                    historial.setObservaciones(observaciones.trim());
                }
                
                boolean creado = historialDAO.crear(historial);
                
                if (creado) {
                    response.sendRedirect("HistorialSolicitudServlet?mensaje=creado_exitoso");
                } else {
                    response.sendRedirect("HistorialSolicitudServlet?error=error_crear");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("HistorialSolicitudServlet?error=parametros_invalidos");
            } catch (IllegalArgumentException e) {
                response.sendRedirect("HistorialSolicitudServlet?error=fecha_invalida");
            }
        } else {
            response.sendRedirect("HistorialSolicitudServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Actualizar un historial existente
     */
    private void actualizarHistorial(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("idHistorial");
        String idSolicitudParam = request.getParameter("idSolicitud");
        String accion = request.getParameter("accionHistorial");
        String fechaAccionParam = request.getParameter("fechaAccion");
        String idUsuarioAccionParam = request.getParameter("idUsuarioAccion");
        String observaciones = request.getParameter("observaciones");
        
        if (idParam != null && idSolicitudParam != null && accion != null && !accion.trim().isEmpty() && fechaAccionParam != null) {
            try {
                int idHistorial = Integer.parseInt(idParam);
                int idSolicitud = Integer.parseInt(idSolicitudParam);
                Timestamp fechaAccion = Timestamp.valueOf(fechaAccionParam);
                
                HistorialSolicitud historial = new HistorialSolicitud();
                historial.setIdHistorial(idHistorial);
                historial.setIdSolicitud(idSolicitud);
                historial.setAccion(accion.trim());
                historial.setFechaAccion(fechaAccion);
                
                // Manejar campos opcionales
                if (idUsuarioAccionParam != null && !idUsuarioAccionParam.isEmpty()) {
                    try {
                        historial.setIdUsuarioAccion(Integer.parseInt(idUsuarioAccionParam));
                    } catch (NumberFormatException e) {
                        historial.setIdUsuarioAccion(null); // Campo opcional puede ser null
                    }
                } else {
                    historial.setIdUsuarioAccion(null);
                }
                
                if (observaciones != null && !observaciones.trim().isEmpty()) {
                    historial.setObservaciones(observaciones.trim());
                } else {
                    historial.setObservaciones(null);
                }
                
                boolean actualizado = historialDAO.actualizar(historial);
                
                if (actualizado) {
                    response.sendRedirect("HistorialSolicitudServlet?mensaje=actualizado_exitoso");
                } else {
                    response.sendRedirect("HistorialSolicitudServlet?error=error_actualizar");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("HistorialSolicitudServlet?error=parametros_invalidos");
            } catch (IllegalArgumentException e) {
                response.sendRedirect("HistorialSolicitudServlet?error=fecha_invalida");
            }
        } else {
            response.sendRedirect("HistorialSolicitudServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Eliminar un historial
     * PRECAUCIÓN: Esta es una tabla de auditoría
     */
    private void eliminarHistorial(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("idHistorial");
        String confirmacion = request.getParameter("confirmacion");
        
        if (idParam != null && !idParam.isEmpty() && "SI".equals(confirmacion)) {
            try {
                int idHistorial = Integer.parseInt(idParam);
                boolean eliminado = historialDAO.eliminar(idHistorial);
                
                if (eliminado) {
                    response.sendRedirect("HistorialSolicitudServlet?mensaje=eliminado_exitoso");
                } else {
                    response.sendRedirect("HistorialSolicitudServlet?error=error_eliminar");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("HistorialSolicitudServlet?error=id_invalido");
            }
        } else if (idParam != null && !idParam.isEmpty()) {
            // Solicitar confirmación para eliminar registro de auditoría
            response.sendRedirect("HistorialSolicitudServlet?accion=confirmar_eliminar&id=" + idParam);
        } else {
            response.sendRedirect("HistorialSolicitudServlet?error=id_requerido");
        }
    }
}
