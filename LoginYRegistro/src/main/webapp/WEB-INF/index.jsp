<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Acceso al Sistema</title>
    <link rel="stylesheet" type="text/css" href="/style.css">
</head>
<body>

<div class="contenedor-dual">
    
    <div class="seccion">
        <h2>Ingresar</h2>
        <form action="/procesa/login" method="POST">
            <div class="form-group">
                <label>Usuario:</label>
                <input type="text" name="nombreUsuarioLogin" required />
            </div>
            <div class="form-group">
                <label>Contraseña:</label>
                <input type="password" name="contrasenaLogin" required />
                <c:if test="${not empty errorLogin}">
                    <span class="error-msg">${errorLogin}</span>
                </c:if>
            </div>
            <button type="submit">Iniciar Sesión</button>
        </form>
    </div>

    <div class="seccion">
        <h2>Crear Cuenta</h2>
        <form:form action="/procesa/registro" method="POST" modelAttribute="nuevoUsuario">
            <div class="form-group">
                <label>Nombre de Usuario:</label>
                <form:input path="nombreUsuario" />
                <form:errors path="nombreUsuario" cssClass="error-msg" />
            </div>
            <div class="form-group">
                <label>Contraseña:</label>
                <form:password path="contrasena" />
                <form:errors path="contrasena" cssClass="error-msg" />
            </div>
            <div class="form-group">
                <label>Confirmar Clave:</label>
                <form:password path="confirmacionContrasena" />
                <form:errors path="confirmacionContrasena" cssClass="error-msg" />
            </div>
            <div class="form-group">
                <label>Correo Electrónico:</label>
                <form:input path="correo" />
                <form:errors path="correo" cssClass="error-msg" />
            </div>
            <div class="form-group">
                <label>Nombre:</label>
                <form:input path="nombre" />
                <form:errors path="nombre" cssClass="error-msg" />
            </div>
            <div class="form-group">
                <label>Apellido:</label>
                <form:input path="apellido" />
                <form:errors path="apellido" cssClass="error-msg" />
            </div>
            <div class="form-group">
                <label>F. de Nacimiento:</label>
                <form:input type="date" path="fechaDeNacimiento" />
                <form:errors path="fechaDeNacimiento" cssClass="error-msg" />
            </div>
            <button type="submit">Registrarse</button>
        </form:form>
    </div>

</div>

</body>
</html>