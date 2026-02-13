<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Resultados IAC</title>
        <meta charset="UTF-8">
        <style>
            body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #e9ecef; padding: 40px; text-align: center; }
            .card { background-color: white; max-width: 500px; margin: 0 auto; padding: 30px; border-radius: 15px; box-shadow: 0 10px 20px rgba(0,0,0,0.1); }
            .resultado-numero { font-size: 3em; font-weight: bold; color: #28a745; margin: 10px 0; }
            .badge { background-color: #17a2b8; color: white; padding: 5px 10px; border-radius: 20px; font-size: 0.9em; }
            .exito { color: green; background-color: #d4edda; padding: 10px; border-radius: 5px; margin-top: 20px; }
            .error { color: red; background-color: #f8d7da; padding: 10px; border-radius: 5px; margin-top: 20px; }
            a { display: inline-block; margin-top: 20px; text-decoration: none; color: #007bff; }
        </style>
    </head>
    <body>
        <div class="card">
            <h2>Resultados para ${datoUsuario.nombre}</h2>
            <hr>
            
            <p>Tu Índice de Adiposidad Corporal es:</p>
            <div class="resultado-numero">
                ${String.format("%.2f", datoUsuario.iac)} %
            </div>
            
            <p><strong>Interpretación:</strong> ${mensajeSalud}</p>
            
            <div style="text-align: left; margin-top: 20px; font-size: 0.9em; color: #555;">
                <p>Estatura: ${datoUsuario.estatura} m</p>
                <p>Cadera: ${datoUsuario.cadera} cm</p>
            </div>

            <% 
                Boolean guardado = (Boolean) request.getAttribute("datoGuardado");
                if (guardado != null && guardado) {
            %>
                <div class="exito">Datos guardados correctamente en la base de datos.</div>
            <% } else { %>
                <div class="error">Error al guardar en la base de datos.</div>
            <% } %>

            <br>
            <a href="${pageContext.request.contextPath}/index.jsp">⬅ Volver a calcular</a>
        </div>
    </body>
</html>