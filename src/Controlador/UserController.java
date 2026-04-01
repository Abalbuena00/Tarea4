/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Modelo.dbConnection;
import Modelo.User;
/**
 *
 * @author Alexç
 */
public class UserController {
    
    //Metodo encargado de insertar los datos 
     public boolean insertarUsuario(User user) {

        String sql = "INSERT INTO usuario (nombre_usuario, nombre, apellido, telefono, correo, contrasena) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = dbConnection.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getNombreUsuario());
            ps.setString(2, user.getNombre());
            ps.setString(3, user.getApellido());
            ps.setString(4, user.getTelefono());
            ps.setString(5, user.getCorreo());
            ps.setString(6, user.getContrasena());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    //Metodo encargado de leer los datos 
    
    public List<User> obtenerUsuarios() {

        List<User> listaUsuarios = new ArrayList<>();

        String sql = "SELECT * FROM usuario";

        try (Connection conn = dbConnection.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User user = new User();

                user.setIdUsuario(rs.getString("idUsuario"));
                user.setNombreUsuario(rs.getString("nombre_usuario"));
                user.setNombre(rs.getString("nombre"));
                user.setApellido(rs.getString("apellido"));
                user.setTelefono(rs.getString("telefono"));
                user.setCorreo(rs.getString("correo"));
                user.setContrasena(rs.getString("contrasena"));

                listaUsuarios.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaUsuarios;
    }
    
    //Metodo para iniciar sesion
    
    public User login(String nombreUsuario, String contrasena) {

    String sql = "SELECT * FROM usuario WHERE nombre_usuario = ? AND contrasena = ?";

    try (Connection conn = dbConnection.getConexion();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, nombreUsuario);
        ps.setString(2, contrasena);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new User(
                rs.getString("idUsuario"),
                rs.getString("nombre_usuario"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("telefono"),
                rs.getString("correo"),
                rs.getString("contrasena")
            );
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
    
    //Metodo para elimina
    
    public boolean eliminarUsuario(String idUsuario) {

    String sql = "DELETE FROM usuario WHERE idUsuario = ?";

    try (Connection conn = dbConnection.getConexion();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, idUsuario);

        int filasAfectadas = ps.executeUpdate();

        return filasAfectadas > 0; //  true si eliminó

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    
    //Metodo para actualizar
    
    public boolean actualizarUsuario(User user) {
    String sql = "UPDATE usuario SET nombre_usuario=?, nombre=?, apellido=?, telefono=?, correo=? WHERE idUsuario=?";

    try (Connection conn = dbConnection.getConexion();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, user.getNombreUsuario());
        ps.setString(2, user.getNombre());
        ps.setString(3, user.getApellido());
        ps.setString(4, user.getTelefono());
        ps.setString(5, user.getCorreo());
        ps.setString(6, user.getIdUsuario());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
}
