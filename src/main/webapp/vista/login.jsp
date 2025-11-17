<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Iniciar Sesión</title>
        <style>
            body {
                font-family: Arial;
                background-color: #f2f2f2;
            }
            .login-container {
                width: 300px;
                margin: 100px auto;
                padding: 20px;
                background: white;
                border-radius: 10px;
                box-shadow: 0 0 10px gray;
            }
            input {
                width: 100%;
                padding: 10px;
                margin: 10px 0;
            }
            button {
                width: 100%;
                padding: 10px;
                background: #007bff;
                color: white;
                border: none;
                cursor: pointer;
            }
            button:hover {
                background: #0056b3;
            }
            .error {
                color: red;
                text-align: center;
            }
        </style>
    </head>
    <body>
        <div class="login-container">
            <h2>Iniciar Sesión</h2>
            <!-- Aquí estaba el error: doble <form> -->
            <form action="${pageContext.request.contextPath}/LoginControlador" method="post">
                <input type="text" name="txtUser" placeholder="Usuario" required>
                <input type="password" name="txtPass" placeholder="Contraseña" required>
                <button type="submit" name="accion" value="Ingresar">Ingresar</button>
            </form>
            <p class="error">${error}</p>
        </div>
    </body>
</html>