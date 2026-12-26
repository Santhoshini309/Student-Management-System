package org.jsp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/findStudent")
public class FindStudent extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/students?user=root&password=root";
            Connection connection = DriverManager.getConnection(url);
            String sql = "SELECT * FROM student_details WHERE id=?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            PrintWriter out = resp.getWriter();
            out.println("<html>");
            out.println("<body>");
            if (resultSet.next()) {
                int sid = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                long number = resultSet.getLong("number");
                String role = resultSet.getString("role");
                out.println("<h2>Student Details</h2>");
                out.println("ID : " + sid);
                out.println("<br>");
                out.println("Name : " + name);
                out.println("<br>");
                out.println("Email : " + email);
                out.println("<br>");
                out.println("Number : " + number);
                out.println("<br>");
                out.println("Role : " + role);
                out.println("<br>");
            } else {
                out.println("<h2>Student Not Found!</h2>");
            }
            out.println("<br>");
            out.println("<a href='findStudent.html'><button>Search Again</button></a>");
            out.println("<br><br>");
            out.println("<a href='HomePage'><button>Back to Home</button></a>");
            out.println("</body>");
            out.println("</html>");
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

