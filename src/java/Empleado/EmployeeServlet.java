package Empleado;

import Database.Database;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.sql.*;

/**
 *
 * @author ddani
 */
@WebServlet(name = "EmployeeServlet", urlPatterns = {"/EmployeeServlet"})
public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            Database db = new Database();

            PreparedStatement pstmt = db.getConnection().prepareStatement("SELECT * FROM Empleados;");
            ResultSet rs = pstmt.executeQuery();

            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                /* TODO output your page here. You may use following sample code. */
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Lista de Empleadot</title>");
                
                out.println("<style>");
                out.println("body { background-color: #222; color: white; font-family: Arial; text-align: center; }");
                out.println("</style>");
                
                out.println("</head>");
                out.println("<body>");
                while (rs.next()) {
                    out.println("<h1>" + rs.getString("Nombre") + " - " + rs.getString("Departamento") + "</h1>");
                    }
                out.println("</body>");
                out.println("</html>");
            }
        } catch (SQLException ex) {
            System.getLogger(EmployeeServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String Nombre = request.getParameter("Nombre");
            String Departamento = request.getParameter("Departamento");
            
            Database db = new Database();

            PreparedStatement pstmt = 
            db.getConnection().prepareStatement("INSERT INTO Empleados (Nombre, Departamento) VALUES (?, ?)");
            
            pstmt.setString(1, Nombre);
            pstmt.setString(2, Departamento);
                      
            
            pstmt.execute();  
            
            response.sendRedirect("EmployeeServlet");
            
        } catch (SQLException ex) {
            System.getLogger(EmployeeServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
