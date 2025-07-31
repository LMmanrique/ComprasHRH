
package Controlador;

import Modelo.EstatusSolicitud;
import ModeloDAO.EstatusSolicitudDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet para manejar operaciones CRUD de la tabla estatus_solicitud
 */
@WebServlet(name = "EstatusSolicitudServlet", urlPatterns = {"/EstatusSolicitudServlet"})
public class EstatusSolicitudServlet extends HttpServlet {
    
    private EstatusSolicitudDAO estatusDAO = new EstatusSolicitudDAO();
    
    /**
     * Maneja peticiones GET - Listar estatus y mostrar formularios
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
                listarEstatus(request, response);
                break;
            case "mostrar":
                mostrarEstatus(request, response);
                break;
            case "nuevo":
                // Redireccionar a formulario de nuevo estatus
                response.sendRedirect("nuevo_estatus.jsp");
                break;
            case "editar":
                editarEstatus(request, response);
                break;
            case "activos":
                listarEstatusActivos(request, response);
                break;
            default:
                listarEstatus(request, response);
                break;
        }
    }
    
    /**
     * Maneja peticiones POST - Crear, actualizar y eliminar estatus
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        switch (accion) {
            case "crear":
                crearEstatus(request, response);
                break;
            case "actualizar":
                actualizarEstatus(request, response);
                break;
            case "eliminar":
                eliminarEstatus(request, response);
                break;
            default:
                response.sendRedirect("EstatusSolicitudServlet");
                break;
        }
    }
    
    /**
     * Listar todos los estatus de solicitud
     */
    private void listarEstatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<EstatusSolicitud> estatusList = estatusDAO.obtenerTodos();
        request.setAttribute("estatusList", estatusList);
        
        // Redireccionar a página de listado
        response.sendRedirect("lista_estatus_solicitud.jsp");
    }
    
    /**
     * Listar solo los estatus activos
     */
    private void listarEstatusActivos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<EstatusSolicitud> estatusActivos = estatusDAO.obtenerActivos();
        request.setAttribute("estatusActivos", estatusActivos);
        
        // Redireccionar a página de estatus activos
        response.sendRedirect("estatus_activos.jsp");
    }
    
    /**
     * Mostrar un estatus específico
     */
    private void mostrarEstatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idEstatus = Integer.parseInt(idParam);
                EstatusSolicitud estatus = estatusDAO.obtenerPorId(idEstatus);
                
                if (estatus != null) {
                    request.setAttribute("estatus", estatus);
                    response.sendRedirect("detalle_estatus.jsp");
                } else {
                    response.sendRedirect("EstatusSolicitudServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("EstatusSolicitudServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("EstatusSolicitudServlet");
        }
    }
    
    /**
     * Preparar formulario de edición
     */
    private void editarEstatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idEstatus = Integer.parseInt(idParam);
                EstatusSolicitud estatus = estatusDAO.obtenerPorId(idEstatus);
                
                if (estatus != null) {
                    request.setAttribute("estatus", estatus);
                    response.sendRedirect("editar_estatus.jsp");
                } else {
                    response.sendRedirect("EstatusSolicitudServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("EstatusSolicitudServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("EstatusSolicitudServlet");
        }
    }
    
    /**
     * Crear un nuevo estatus de solicitud
     */
    private void crearEstatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String nombreEstatus = request.getParameter("nombre_estatus");
        String descripcion = request.getParameter("descripcion");
        String color = request.getParameter("color");
        String activoParam = request.getParameter("activo");
        
        if (nombreEstatus != null && !nombreEstatus.trim().isEmpty()) {
            EstatusSolicitud estatus = new EstatusSolicitud();
            estatus.setNombreEstatus(nombreEstatus.trim());
            
            // Manejar campos opcionales
            if (descripcion != null && !descripcion.trim().isEmpty()) {
                estatus.setDescripcion(descripcion.trim());
            }
            
            if (color != null && !color.trim().isEmpty()) {
                estatus.setColor(color.trim());
            }
            
            if (activoParam != null && !activoParam.isEmpty()) {
                try {
                    estatus.setActivo(Boolean.parseBoolean(activoParam));
                } catch (Exception e) {
                    estatus.setActivo(null); // Campo opcional puede ser null
                }
            }
            
            boolean creado = estatusDAO.crear(estatus);
            
            if (creado) {
                response.sendRedirect("EstatusSolicitudServlet?mensaje=creado_exitoso");
            } else {
                response.sendRedirect("EstatusSolicitudServlet?error=error_crear");
            }
        } else {
            response.sendRedirect("EstatusSolicitudServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Actualizar un estatus de solicitud existente
     */
    private void actualizarEstatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_estatus");
        String nombreEstatus = request.getParameter("nombre_estatus");
        String descripcion = request.getParameter("descripcion");
        String color = request.getParameter("color");
        String activoParam = request.getParameter("activo");
        
        if (idParam != null && nombreEstatus != null && !nombreEstatus.trim().isEmpty()) {
            try {
                int idEstatus = Integer.parseInt(idParam);
                
                EstatusSolicitud estatus = new EstatusSolicitud();
                estatus.setIdEstatus(idEstatus);
                estatus.setNombreEstatus(nombreEstatus.trim());
                
                // Manejar campos opcionales
                if (descripcion != null && !descripcion.trim().isEmpty()) {
                    estatus.setDescripcion(descripcion.trim());
                } else {
                    estatus.setDescripcion(null);
                }
                
                if (color != null && !color.trim().isEmpty()) {
                    estatus.setColor(color.trim());
                } else {
                    estatus.setColor(null);
                }
                
                if (activoParam != null && !activoParam.isEmpty()) {
                    try {
                        estatus.setActivo(Boolean.parseBoolean(activoParam));
                    } catch (Exception e) {
                        estatus.setActivo(null);
                    }
                } else {
                    estatus.setActivo(null);
                }
                
                boolean actualizado = estatusDAO.actualizar(estatus);
                
                if (actualizado) {
                    response.sendRedirect("EstatusSolicitudServlet?mensaje=actualizado_exitoso");
                } else {
                    response.sendRedirect("EstatusSolicitudServlet?error=error_actualizar");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("EstatusSolicitudServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("EstatusSolicitudServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Eliminar un estatus de solicitud
     */
    private void eliminarEstatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id_estatus");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idEstatus = Integer.parseInt(idParam);
                boolean eliminado = estatusDAO.eliminar(idEstatus);
                
                if (eliminado) {
                    response.sendRedirect("EstatusSolicitudServlet?mensaje=eliminado_exitoso");
                } else {
                    response.sendRedirect("EstatusSolicitudServlet?error=error_eliminar");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("EstatusSolicitudServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("EstatusSolicitudServlet?error=id_requerido");
        }
    }
}
