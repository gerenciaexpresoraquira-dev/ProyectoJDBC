package com.mycompany.proyectojdbc;

import com.mycompany.proyectojdbc.dao.UsuarioDAO;

public class ProyectoJDBC {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        usuarioDAO.insertarUsuario("Vanessa", "vanessa@gmail.com");
        usuarioDAO.mostrarUsuarios();
        usuarioDAO.actualizarUsuario(6, "Vanessa Actualizada", "nuevo@gmail.com");
        usuarioDAO.eliminarUsuario(7);
        

    }

}



