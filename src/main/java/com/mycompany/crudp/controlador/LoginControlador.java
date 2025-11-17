/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudp.controlador;

import com.mycompany.crudp.modelo.Usuario;
import com.mycompany.crudp.modelo.dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 *
 * @author JordyN
 */
public class LoginControlador extends HttpServlet {

    UsuarioDAO dao = new UsuarioDAO();
    Usuario u = new Usuario();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion.equalsIgnoreCase("Ingresar")) {
            String user = request.getParameter("txtUser");
            String pass = request.getParameter("txtPass");
            u = dao.validar(user, pass);
            if (u != null) {
                HttpSession session = request.getSession();
                session.setAttribute("usuario", u);

                // ✅ Redirige al servlet que carga los datos automáticamente
                response.sendRedirect(request.getContextPath() + "/ProductoControlador?accion=listar");
            } else {
                request.setAttribute("error", "Usuario o contraseña incorrectos");
                request.getRequestDispatcher("vista/login.jsp").forward(request, response);
            }
        }
    }
}
