package com.mycompany.proyectotransporteweb;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ReservaServlet")
public class ReservaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String destino = request.getParameter("destino");
        String origen = request.getParameter("origen");
        String fecha = request.getParameter("fecha");
        String hora = request.getParameter("hora");
        String personas = request.getParameter("personas");

        request.setAttribute("nombre", nombre);
request.setAttribute("origen", origen);
request.setAttribute("destino", destino);
request.setAttribute("fecha", fecha);
request.setAttribute("hora", hora);
request.setAttribute("personas", personas);
request.getRequestDispatcher("resultado.jsp").forward(request, response);



    }

@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    response.setContentType("text/html");

    response.getWriter().println("<h1>Consulta de reservas funcionando con GET</h1>");

}
}







