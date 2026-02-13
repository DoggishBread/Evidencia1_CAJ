<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Calculadora IAC</title>
        <meta charset="UTF-8">
        <style>
            body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f0f2f5; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
            .container { background-color: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); width: 400px; }
            h1 { text-align: center; color: #333; }
            label { display: block; margin-top: 10px; color: #666; }
            input, select { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; }
            button { width: 100%; padding: 12px; margin-top: 20px; background-color: #007bff; color: white; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; transition: background 0.3s; }
            button:hover { background-color: #0056b3; }
        </style>
    </head>
    <body>
        <div class="container">
            <h1>Calculadora de IAC</h1>
            <p style="text-align: center; font-size: 0.9em; color: #888;">Índice de Adiposidad Corporal</p>
            
            <form action="IACServlet" method="POST">
                <label>Nombre completo:</label>
                <input type="text" name="nombre" required placeholder="Ej. Juan Pérez">

                <label>Edad:</label>
                <input type="number" name="edad" required min="1" max="120">

                <label>Sexo:</label>
                <select name="sexo">
                    <option value="Masculino">Masculino</option>
                    <option value="Femenino">Femenino</option>
                </select>

                <label>Estatura (en metros):</label>
                <input type="number" name="estatura" step="0.01" required placeholder="Ej. 1.75">

                <label>Peso (en Kg - solo informativo):</label>
                <input type="number" name="peso" step="0.1" required placeholder="Ej. 70.5">

                <label>Circunferencia de cadera (cm):</label>
                <input type="number" name="cadera" step="0.1" required placeholder="Ej. 95.0">

                <button type="submit">Calcular y guardar</button>
            </form>
        </div>
    </body>
</html>