<%--
  Created by IntelliJ IDEA.
  User: bryan
  Date: 10/11/2025
  Time: 18:49
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login Usuario</title>
</head>
<body>
<h1>Inicio de Sesion</h1>
<div>
    <form action="/cabeceros/login" method="post">
        <div>
            <label for="usuario">Ingresar el usuario</label>
            <input type="text" name="user" id="user">
        </div>
        <div>
            <label for="password">Ingresar la contraseña:</label>
            <input type="password" name="password" id="password">
        </div>
    </form>
</div>
</body>
</html>
