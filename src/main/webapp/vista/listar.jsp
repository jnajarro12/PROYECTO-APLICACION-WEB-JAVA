<%-- 
    Document   : listar
    Created on : 16 oct 2025, 20:47:31
    Author     : JordyN
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/7.0.1/css/all.min.css" integrity="sha512-2SwdPD6INVrV/lHTZbO2nodKhrnDdJK9/kg2XD1r9uGqPo1cUbujc+IYdlYdEErWNu69gVcYgdxlmVmzTWnetw==" crossorigin="anonymous" referrerpolicy="no-referrer" />
        <title>Productos</title>
    </head>
    <body>
        <div class="container mt-3">
            <div class="card">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center mb-3">
                        <h3>GESTIÓN DE PRODUCTOS TD</h3>
                        <img src="img/logo.png" alt="Logo" class="img-fluid" style="height: 100px;">
                    </div>
                    <hr />
                    <a href="ProductoControlador?accion=nuevo" class="btn btn-success btn-sm">
                        <i class="fa fa-plus-circle"></i> NUEVO
                    </a>
                    <a href="ProductoControlador?accion=imprimir" class="btn btn-primary btn-sm">
                        <i class="fa fa-print"></i> IMPRIMIR DETALLE
                    </a>
                    <a href="vista/venta.jsp" class="btn btn-warning btn-sm">
                        <i class="fa fa-shopping-cart"></i> VENTA
                    </a>
                    <a href="CerrarSesionControlador" class="btn btn-danger btn-sm">
                        <i class="fa fa-sign-out-alt"></i> CERRAR SESIÓN
                    </a>
                    <jsp:include page="../components/Mensaje.jsp"/>
                    <table class="table table-bordered table-striped mt-2">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>NOMBRE</th>
                                <th>CATEGORIA</th>
                                <th>TALLA</th>
                                <th>COLOR</th>
                                <th>PRECIO</th>
                                <th>STOCK</th>
                                <th>ACCIÓN</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${productos}" var="item">
                                <tr>
                                    <td>${item.id_producto}</td>
                                    <td>${item.nombre}</td>
                                    <td>${item.categoria}</td>
                                    <td>${item.talla}</td>
                                    <td>${item.color}</td>
                                    <td>${item.precio}</td>
                                    <td>${item.stock}</td>
                                    <td>
                                        <a href="ProductoControlador?accion=editar&id_producto=${item.id_producto}" class="btn btn-info btn-sm">
                                            <i class="fa fa-edit"></i>
                                        </a>
                                        <a href="ProductoControlador?accion=eliminar&id_producto=${item.id_producto}" 
                                           onclick="return confirm('Quieres eliminar el producto con ID ${item.id_producto}')"class="btn btn-danger btn-sm">
                                            <i class="fa fa-trash"></i>
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${productos.size() == 0}">
                                <tr>
                                    <td colspan="5">No hay registros</td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </body>
</html>
