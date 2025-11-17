<%-- 
    Document   : nuevo
    Created on : 16 oct 2025, 22:04:26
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
        <title>Form Producto</title>
    </head>
    <body>
        <div class="container mt-3">
            <div class="card">
                <div class="card-body">
                    <h3>${producto.id_producto == 0 ? "Nuevo": "Editar"} Producto</h3>
                    <hr />
                    <form action="ProductoControlador" method="post">
                        <div class="mb-3">
                            <label>Nombre:</label>
                            <input value="${producto.nombre}" name="nombre" type="text" maxlength="50" class="form-control" required="">
                        </div>

                        <div class="mb-3">
                            <label>Categoria:</label>
                            <input value="${producto.categoria}" name="categoria" type="text" maxlength="50" class="form-control" required="">
                        </div>
                        <div class="mb-3">
                            <label>Talla:</label>
                            <input value="${producto.talla}" name="talla" type="text" maxlength="50" class="form-control" required="">
                        </div>
                        <div class="mb-3">
                            <label>Color:</label>
                            <input value="${producto.color}" name="color" type="text" maxlength="50" class="form-control" required="">
                        </div>
                        <div class="mb-3">
                            <label>Precio:</label>
                            <input value="${producto.precio}" name="precio" type="number" step="0.01" class="form-control" required="">
                        </div>
                        <div class="mb-3">
                            <label>Stock:</label>
                            <input value="${producto.stock}" name="Stock" type="number" class="form-control" required="">
                        </div>
                        <div class="mb-3">
                            <input type="hidden" name="id_producto" value="${producto.id_producto}">
                            <input type="hidden" name="accion" value="guardar">
                            <button class="btn btn-primary btn-sm">
                                <i class="fa fa-save"></i>Guardar
                            </button>
                            <a href="ProductoControlador?accion=listar" class="btn btn-dark btn-sm">
                                <i class="fa fa-arrow-left"></i>Regresar
                            </a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </body>
</html>
