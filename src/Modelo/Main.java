/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import Controlador.UserController;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Alexç
 */
public class Main {
    public static void main(String[] args) {
        //dbConnection.getConexion();
        
        UserController controller = new UserController();

        List<User> usuarios = controller.obtenerUsuarios();

        for (User u : usuarios) {
            System.out.println("ID: " + u.getIdUsuario());
            System.out.println("Usuario: " + u.getNombreUsuario());
            System.out.println("Nombre: " + u.getNombre() + " " + u.getApellido());
            System.out.println("Correo: " + u.getCorreo());
            System.out.println("------------------------");
        }
    }
    
    
}
