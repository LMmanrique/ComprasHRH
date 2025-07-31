package ModeloDAO;
import Modelo.cargo;
import Configuraciones.conexion;
import Modelo.usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DaoUsuario extends conexion {

    public usuario identificar(usuario user) throws SQLException {
        String sql = 
            "SELECT u.idusuario, c.nombrecargo, e.nombre, e.cui, e.colegiado " +
            "FROM usuario u " +
            "JOIN cargo c ON u.idcargo = c.idcargo " +
            "JOIN empleado e ON u.idusuario = e.idusuario " +
            "WHERE u.estado = 1 " +
            "  AND u.nombreusuario = ? " +
            "  AND u.clave = ?";

        try (Connection cn = this.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, user.getNombreUsuario());
            ps.setString(2, user.getClave());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario usu = new usuario();
                    usu.setId_usuario(rs.getInt("idusuario"));
                    usu.setNombreUsuario(user.getNombreUsuario());
                    usu.setCargo(rs.getString("nombrecargo"));
                    usu.setEstado(true);
                    usu.setNombrecompleto(rs.getString("nombre"));
                    usu.setCUI(rs.getString("cui"));
                    usu.setColegiado(rs.getString("colegiado"));
                    return usu;
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }
}