<%-- 
    Document   : index
    Created on : 16 oct 2025, 20:40:37
    Author     : JordyN
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>INICIO</title>
    </head>
    <body>
        <%
        response.sendRedirect("ProductoControlador?accion=listar");
        %>
    </body>
</html>
