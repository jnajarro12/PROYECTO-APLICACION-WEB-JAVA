<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.crudp.modelo.Usuario"%>
<%
    HttpSession sessionOk = request.getSession(false);
    Usuario u = (Usuario) sessionOk.getAttribute("usuario");
    if (u == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Bienvenido</title>
</head>
<body>
    <h1>Bienvenido, <%= u.getUsuario() %> 👋</h1>
    <a href="../LoginControlador?accion=Cerrar">Cerrar sesión</a>
</body>
</html>