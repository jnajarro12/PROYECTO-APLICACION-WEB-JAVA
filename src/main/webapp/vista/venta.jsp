<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Realizar Venta</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="container mt-5">
        <h3>Registrar Venta</h3>
        <form action="../ProductoControlador" method="post">
            <input type="hidden" name="accion" value="vender">

            <div class="mb-3">
                <label for="codigo" class="form-label">Código del Producto:</label>
                <input type="number" name="codigo" id="codigo" class="form-control" required>
            </div>
            <div class="mb-3">
                <label for="cantidad" class="form-label">Cantidad a Vender:</label>
                <input type="number" name="cantidad" id="cantidad" class="form-control" required>
            </div>

            <button type="submit" class="btn btn-success">Vender</button>
            <a href="${pageContext.request.contextPath}/ProductoControlador?accion=listar" class="btn btn-secondary">Regresar</a>
        </form>

        <p class="text-danger mt-3">${error}</p>
        <p class="text-success mt-3">${mensaje}</p>
    </body>
</html>