package com.mycompany.proyectojdbc.dao;
import com.mycompany.proyectojdbc.conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class UsuarioDAO {

    Conexion objetoConexion = new Conexion();

    public void insertarUsuario(String nombre, String correo) {

        String consulta = "INSERT INTO usuarios(nombre, correo) VALUES (?, ?)";

        try {

            Connection conexion = objetoConexion.establecerConexion();

            PreparedStatement ps = conexion.prepareStatement(consulta);

            ps.setString(1, nombre);
            ps.setString(2, correo);

            ps.executeUpdate();

            System.out.println("Usuario insertado correctamente");

        } catch (Exception e) {

            System.out.println("Error al insertar: " + e.toString());

        }

    }
public void mostrarUsuarios() {

    String consulta = "SELECT * FROM usuarios";

    try {

        Connection conexion = objetoConexion.establecerConexion();

        PreparedStatement ps = conexion.prepareStatement(consulta);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                "ID: " + rs.getInt("id") +
                " Nombre: " + rs.getString("nombre") +
                " Correo: " + rs.getString("correo")
            );

        }

    } catch (Exception e) {

        System.out.println("Error al consultar: " + e.toString());
        

}}
public void actualizarUsuario(int id, String nombre, String correo) {

    String consulta = "UPDATE usuarios SET nombre=?, correo=? WHERE id=?";

    try {

        Connection conexion = objetoConexion.establecerConexion();

        PreparedStatement ps = conexion.prepareStatement(consulta);

        ps.setString(1, nombre);
        ps.setString(2, correo);
        ps.setInt(3, id);

        ps.executeUpdate();

        System.out.println("Usuario actualizado correctamente");

        } catch (Exception e) {

        System.out.println("Error al actualizar: " + e.toString());

    }}
public void eliminarUsuario(int id) {

    String consulta = "DELETE FROM usuarios WHERE id=?";

    try {

        Connection conexion = objetoConexion.establecerConexion();

        PreparedStatement ps = conexion.prepareStatement(consulta);

        ps.setInt(1, id);

        ps.executeUpdate();

        System.out.println("Usuario eliminado correctamente");

    } catch (Exception e) {

        System.out.println("Error al eliminar: " + e.toString());

    }

}
  }





    







