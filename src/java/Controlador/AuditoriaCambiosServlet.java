
package Controlador;

import Modelo.AuditoriaCambios;
import ModeloDAO.AuditoriaCambiosDAO;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet para manejar operaciones CRUD de la tabla auditoria_cambios
 * Tabla de auditoría crítica - manejar eliminaciones con extrema precaución
 */
@WebServlet(name = "AuditoriaCambiosServlet", urlPatterns = {"/AuditoriaCambiosServlet"})
public class AuditoriaCambiosServlet extends HttpServlet {
    
    private AuditoriaCambiosDAO auditoriaDAO = new AuditoriaCambiosDAO();
    
    /**
     * Maneja peticiones GET - Listar auditorías y mostrar formularios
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
                listarAuditorias(request, response);
                break;
            case "mostrar":
                mostrarAuditoria(request, response);
                break;
            case "nuevo":
                // Redireccionar a formulario de nueva auditoría
                response.sendRedirect("nueva_auditoria.jsp");
                break;
            case "editar":
                editarAuditoria(request, response);
                break;
            case "porTabla":
                listarPorTabla(request, response);
                break;
            case "porUsuario":
                listarPorUsuario(request, response);
                break;
            case "porFecha":
                listarPorFecha(request, response);
                break;
            default:
                listarAuditorias(request, response);
                break;
        }
    }
    
    /**
     * Maneja peticiones POST - Crear, actualizar y eliminar auditorías
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        switch (accion) {
            case "crear":
                crearAuditoria(request, response);
                break;
            case "actualizar":
                actualizarAuditoria(request, response);
                break;
            case "eliminar":
                eliminarAuditoria(request, response);
                break;
            default:
                response.sendRedirect("AuditoriaCambiosServlet");
                break;
        }
    }
    
    /**
     * Listar todas las auditorías
     */
    private void listarAuditorias(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<AuditoriaCambios> auditorias = auditoriaDAO.obtenerTodos();
        request.setAttribute("auditorias", auditorias);
        
        // Redireccionar a página de listado
        response.sendRedirect("lista_auditorias.jsp");
    }
    
    /**
     * Mostrar una auditoría específica
     */
    private void mostrarAuditoria(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idAuditoria = Integer.parseInt(idParam);
                AuditoriaCambios auditoria = auditoriaDAO.obtenerPorId(idAuditoria);
                
                if (auditoria != null) {
                    request.setAttribute("auditoria", auditoria);
                    response.sendRedirect("detalle_auditoria.jsp");
                } else {
                    response.sendRedirect("AuditoriaCambiosServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("AuditoriaCambiosServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("AuditoriaCambiosServlet");
        }
    }
    
    /**
     * Preparar formulario de edición
     */
    private void editarAuditoria(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idAuditoria = Integer.parseInt(idParam);
                AuditoriaCambios auditoria = auditoriaDAO.obtenerPorId(idAuditoria);
                
                if (auditoria != null) {
                    request.setAttribute("auditoria", auditoria);
                    response.sendRedirect("editar_auditoria.jsp");
                } else {
                    response.sendRedirect("AuditoriaCambiosServlet?error=no_encontrado");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("AuditoriaCambiosServlet?error=id_invalido");
            }
        } else {
            response.sendRedirect("AuditoriaCambiosServlet");
        }
    }
    
    /**
     * Listar auditorías por tabla
     */
    private void listarPorTabla(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String tablaAfectada = request.getParameter("tablaAfectada");
        
        if (tablaAfectada != null && !tablaAfectada.trim().isEmpty()) {
            List<AuditoriaCambios> auditorias = auditoriaDAO.obtenerPorTabla(tablaAfectada.trim());
            request.setAttribute("auditorias", auditorias);
            request.setAttribute("filtro", "tabla");
            request.setAttribute("valorFiltro", tablaAfectada);
            
            response.sendRedirect("lista_auditorias.jsp");
        } else {
            response.sendRedirect("AuditoriaCambiosServlet");
        }
    }
    
    /**
     * Listar auditorías por usuario
     */
    private void listarPorUsuario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idUsuarioParam = request.getParameter("idUsuario");
        
        if (idUsuarioParam != null && !idUsuarioParam.isEmpty()) {
            try {
                int idUsuario = Integer.parseInt(idUsuarioParam);
                List<AuditoriaCambios> auditorias = auditoriaDAO.obtenerPorUsuario(idUsuario);
                request.setAttribute("auditorias", auditorias);
                request.setAttribute("filtro", "usuario");
                request.setAttribute("valorFiltro", idUsuario);
                
                response.sendRedirect("lista_auditorias.jsp");
                
            } catch (NumberFormatException e) {
                response.sendRedirect("AuditoriaCambiosServlet?error=id_usuario_invalido");
            }
        } else {
            response.sendRedirect("AuditoriaCambiosServlet");
        }
    }
    
    /**
     * Listar auditorías por rango de fechas
     */
    private void listarPorFecha(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String fechaInicioParam = request.getParameter("fechaInicio");
        String fechaFinParam = request.getParameter("fechaFin");
        
        if (fechaInicioParam != null && fechaFinParam != null) {
            try {
                Timestamp fechaInicio = Timestamp.valueOf(fechaInicioParam);
                Timestamp fechaFin = Timestamp.valueOf(fechaFinParam);
                
                List<AuditoriaCambios> auditorias = auditoriaDAO.obtenerPorFecha(fechaInicio, fechaFin);
                request.setAttribute("auditorias", auditorias);
                request.setAttribute("filtro", "fecha");
                request.setAttribute("valorFiltro", fechaInicioParam + " - " + fechaFinParam);
                
                response.sendRedirect("lista_auditorias.jsp");
                
            } catch (IllegalArgumentException e) {
                response.sendRedirect("AuditoriaCambiosServlet?error=fechas_invalidas");
            }
        } else {
            response.sendRedirect("AuditoriaCambiosServlet");
        }
    }
    
    /**
     * Crear una nueva auditoría
     */
    private void crearAuditoria(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String tablaAfectada = request.getParameter("tablaAfectada");
        String idRegistroParam = request.getParameter("idRegistro");
        String accionEnum = request.getParameter("accion");
        String idUsuarioParam = request.getParameter("idUsuario");
        String fechaCambioParam = request.getParameter("fechaCambio");
        String valoresAnteriores = request.getParameter("valoresAnteriores");
        String valoresNuevos = request.getParameter("valoresNuevos");
        String ipUsuario = request.getParameter("ipUsuario");
        String userAgent = request.getParameter("userAgent");
        
        if (tablaAfectada != null && !tablaAfectada.trim().isEmpty() && 
            idRegistroParam != null && accionEnum != null && !accionEnum.trim().isEmpty() &&
            idUsuarioParam != null && fechaCambioParam != null && 
            valoresAnteriores != null && !valoresAnteriores.trim().isEmpty()) {
            
            try {
                int idRegistro = Integer.parseInt(idRegistroParam);
                int idUsuario = Integer.parseInt(idUsuarioParam);
                Timestamp fechaCambio = Timestamp.valueOf(fechaCambioParam);
                
                // Validar ENUM
                if (!accionEnum.equals("INSERT") && !accionEnum.equals("UPDATE") && !accionEnum.equals("DELETE")) {
                    response.sendRedirect("AuditoriaCambiosServlet?error=accion_invalida");
                    return;
                }
                
                AuditoriaCambios auditoria = new AuditoriaCambios();
                auditoria.setTablaAfectada(tablaAfectada.trim());
                auditoria.setIdRegistro(idRegistro);
                auditoria.setAccion(accionEnum.trim());
                auditoria.setIdUsuario(idUsuario);
                auditoria.setFechaCambio(fechaCambio);
                auditoria.setValoresAnteriores(valoresAnteriores.trim());
                
                // Manejar campos opcionales
                if (valoresNuevos != null && !valoresNuevos.trim().isEmpty()) {
                    auditoria.setValoresNuevos(valoresNuevos.trim());
                }
                
                if (ipUsuario != null && !ipUsuario.trim().isEmpty()) {
                    auditoria.setIpUsuario(ipUsuario.trim());
                }
                
                if (userAgent != null && !userAgent.trim().isEmpty()) {
                    auditoria.setUserAgent(userAgent.trim());
                }
                
                boolean creado = auditoriaDAO.crear(auditoria);
                
                if (creado) {
                    response.sendRedirect("AuditoriaCambiosServlet?mensaje=creado_exitoso");
                } else {
                    response.sendRedirect("AuditoriaCambiosServlet?error=error_crear");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("AuditoriaCambiosServlet?error=parametros_invalidos");
            } catch (IllegalArgumentException e) {
                response.sendRedirect("AuditoriaCambiosServlet?error=fecha_invalida");
            }
        } else {
            response.sendRedirect("AuditoriaCambiosServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Actualizar una auditoría existente
     */
    private void actualizarAuditoria(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("idAuditoria");
        String tablaAfectada = request.getParameter("tablaAfectada");
        String idRegistroParam = request.getParameter("idRegistro");
        String accionEnum = request.getParameter("accion");
        String idUsuarioParam = request.getParameter("idUsuario");
        String fechaCambioParam = request.getParameter("fechaCambio");
        String valoresAnteriores = request.getParameter("valoresAnteriores");
        String valoresNuevos = request.getParameter("valoresNuevos");
        String ipUsuario = request.getParameter("ipUsuario");
        String userAgent = request.getParameter("userAgent");
        
        if (idParam != null && tablaAfectada != null && !tablaAfectada.trim().isEmpty() && 
            idRegistroParam != null && accionEnum != null && !accionEnum.trim().isEmpty() &&
            idUsuarioParam != null && fechaCambioParam != null && 
            valoresAnteriores != null && !valoresAnteriores.trim().isEmpty()) {
            
            try {
                int idAuditoria = Integer.parseInt(idParam);
                int idRegistro = Integer.parseInt(idRegistroParam);
                int idUsuario = Integer.parseInt(idUsuarioParam);
                Timestamp fechaCambio = Timestamp.valueOf(fechaCambioParam);
                
                // Validar ENUM
                if (!accionEnum.equals("INSERT") && !accionEnum.equals("UPDATE") && !accionEnum.equals("DELETE")) {
                    response.sendRedirect("AuditoriaCambiosServlet?error=accion_invalida");
                    return;
                }
                
                AuditoriaCambios auditoria = new AuditoriaCambios();
                auditoria.setIdAuditoria(idAuditoria);
                auditoria.setTablaAfectada(tablaAfectada.trim());
                auditoria.setIdRegistro(idRegistro);
                auditoria.setAccion(accionEnum.trim());
                auditoria.setIdUsuario(idUsuario);
                auditoria.setFechaCambio(fechaCambio);
                auditoria.setValoresAnteriores(valoresAnteriores.trim());
                
                // Manejar campos opcionales
                if (valoresNuevos != null && !valoresNuevos.trim().isEmpty()) {
                    auditoria.setValoresNuevos(valoresNuevos.trim());
                } else {
                    auditoria.setValoresNuevos(null);
                }
                
                if (ipUsuario != null && !ipUsuario.trim().isEmpty()) {
                    auditoria.setIpUsuario(ipUsuario.trim());
                } else {
                    auditoria.setIpUsuario(null);
                }
                
                if (userAgent != null && !userAgent.trim().isEmpty()) {
                    auditoria.setUserAgent(userAgent.trim());
                } else {
                    auditoria.setUserAgent(null);
                }
                
                boolean actualizado = auditoriaDAO.actualizar(auditoria);
                
                if (actualizado) {
                    response.sendRedirect("AuditoriaCambiosServlet?mensaje=actualizado_exitoso");
                } else {
                    response.sendRedirect("AuditoriaCambiosServlet?error=error_actualizar");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("AuditoriaCambiosServlet?error=parametros_invalidos");
            } catch (IllegalArgumentException e) {
                response.sendRedirect("AuditoriaCambiosServlet?error=fecha_invalida");
            }
        } else {
            response.sendRedirect("AuditoriaCambiosServlet?error=datos_incompletos");
        }
    }
    
    /**
     * Eliminar una auditoría
     * PRECAUCIÓN EXTREMA: Esta es una tabla de auditoría crítica
     */
    private void eliminarAuditoria(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("idAuditoria");
        String confirmacion = request.getParameter("confirmacion");
        String autorizacion = request.getParameter("autorizacion");
        
        if (idParam != null && !idParam.isEmpty() && "SI".equals(confirmacion) && "AUTORIZADO".equals(autorizacion)) {
            try {
                int idAuditoria = Integer.parseInt(idParam);
                boolean eliminado = auditoriaDAO.eliminar(idAuditoria);
                
                if (eliminado) {
                    response.sendRedirect("AuditoriaCambiosServlet?mensaje=eliminado_exitoso");
                } else {
                    response.sendRedirect("AuditoriaCambiosServlet?error=error_eliminar");
                }
                
            } catch (NumberFormatException e) {
                response.sendRedirect("AuditoriaCambiosServlet?error=id_invalido");
            }
        } else if (idParam != null && !idParam.isEmpty()) {
            // Solicitar confirmación y autorización para eliminar registro de auditoría crítico
            response.sendRedirect("AuditoriaCambiosServlet?accion=confirmar_eliminar&id=" + idParam);
        } else {
            response.sendRedirect("AuditoriaCambiosServlet?error=id_requerido");
        }
    }
}
