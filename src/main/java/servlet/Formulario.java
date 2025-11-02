package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.Period;

@WebServlet("/servletFormulario")
public class Formulario extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Configurar tipo de contenido
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        // Obtener datos del formulario
        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        String cedula = req.getParameter("cedula");
        String carrera = req.getParameter("carrera");
        String fechaNacimiento = req.getParameter("fechaNacimiento");

        // Valores por defecto si están vacíos
        if (nombre == null || nombre.isEmpty()) nombre = "(sin nombre)";
        if (apellido == null || apellido.isEmpty()) apellido = "(sin apellido)";
        if (carrera == null || carrera.isEmpty()) carrera = "Desarrollo de Software";

        // Validar cédula (exactamente 10 dígitos)
        boolean cedulaValida = cedula != null && cedula.matches("\\d{10}");
        String cedulaMostrar;
        if (cedula == null || cedula.isEmpty()) {
            cedulaMostrar = "(inválida)";
        } else if (cedulaValida) {
            cedulaMostrar = cedula + " (válida)";
        } else {
            cedulaMostrar = cedula + " (inválida)";
        }

        // Calcular edad si se ingresó fecha
        Period edad = null;
        if (fechaNacimiento != null && !fechaNacimiento.isEmpty()) {
            try {
                LocalDate fechaNac = LocalDate.parse(fechaNacimiento);
                LocalDate hoy = LocalDate.now();
                edad = Period.between(fechaNac, hoy);
            } catch (Exception e) {
                edad = null; // si hay error de formato
            }
        }

        // Imprimir HTML usando tu formato
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Servlet Formulario</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Servlet Formulario</h1>");
        out.println("<h2>");

        out.println("Nombre: " + nombre + "<br>");
        out.println("Apellido: " + apellido + "<br>");
        out.println("Cédula: " + cedulaMostrar + "<br>");
        out.println("Carrera: " + carrera + "<br>");
        if (edad != null) {
            out.println("Edad: " + edad.getYears() + " años, " + edad.getMonths() + " meses y " + edad.getDays() + " días<br>");
        } else {
            out.println("Edad: no se ingresó fecha de nacimiento<br>");
        }

        // Enlace para volver al formulario
        out.println("<br><a href='index.html'>Volver</a>");

        out.println("</h2>");
        out.println("</body>");
        out.println("</html>");
    }
}


