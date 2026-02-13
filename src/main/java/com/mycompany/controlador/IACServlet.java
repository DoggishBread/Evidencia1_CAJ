package com.mycompany.controlador;

import com.mycompany.dao.UsuarioDAO;
import com.mycompany.modelo.CalculadoraService;
import com.mycompany.modelo.Usuario;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "IACServlet", urlPatterns = {"/IACServlet"})
public class IACServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // 1. Recibir datos del formulario (JSP)
            String nombre = request.getParameter("nombre");
            int edad = Integer.parseInt(request.getParameter("edad"));
            String sexo = request.getParameter("sexo");
            double estatura = Double.parseDouble(request.getParameter("estatura"));
            double peso = Double.parseDouble(request.getParameter("peso"));
            double cadera = Double.parseDouble(request.getParameter("cadera"));

            // 2. Calcular el IAC (Usando el Servicio)
            double iac = CalculadoraService.calcularIAC(cadera, estatura);

            // 3. Crear el objeto Usuario (Modelo)
            Usuario usuario = new Usuario(nombre, edad, sexo, estatura, peso, cadera);
            usuario.setIac(iac); // Guardamos el resultado en el objeto

            // 4. Guardar en Base de Datos (Usando el DAO)
            UsuarioDAO dao = new UsuarioDAO();
            boolean guardado = dao.insertarUsuario(usuario);

            // 5. Preparar respuesta para la vista
            request.setAttribute("datoUsuario", usuario);
            request.setAttribute("datoGuardado", guardado);
            
            // Opcional: Mandar un mensaje de salud
            String mensajeSalud = "";
            if(sexo.equals("Masculino") && iac > 25) mensajeSalud = "Precaución: Nivel alto.";
            else if(sexo.equals("Femenino") && iac > 38) mensajeSalud = "Precaución: Nivel alto.";
            else mensajeSalud = "Nivel dentro de rangos normales.";
            
            request.setAttribute("mensajeSalud", mensajeSalud);

            // 6. Enviar al JSP de resultado
            request.getRequestDispatcher("resultado.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            response.getWriter().println("Error: Por favor ingresa números válidos.");
        } catch (Exception e) {
            response.getWriter().println("Error en el servidor: " + e.getMessage());
        }
    }
}