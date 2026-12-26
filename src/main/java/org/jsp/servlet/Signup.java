//package org.jsp.servlet;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/signup")
//public class Signup extends HttpServlet {
//
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        String email = req.getParameter("email");
//        String password = req.getParameter("password");
//        
//        // System.out.println(email);
//        // System.out.println(password);
//
//        PrintWriter out = resp.getWriter();
//
//        out.println("<html>");
//        out.println("<body>");
//
//        Connection connection = null;
//        PreparedStatement preparedStatement = null;
//        ResultSet resultSet = null;
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            String url = "jdbc:mysql://localhost:3306/students?user=root&password=root";
//            connection = DriverManager.getConnection(url);
//
//            String sql = "SELECT * FROM student_details WHERE email=?";
//            preparedStatement = connection.prepareStatement(sql);
//
//            preparedStatement.setString(1, email);
//
//            resultSet = preparedStatement.executeQuery();
//
//            if (resultSet.next()) {
//                String dbPassword = resultSet.getString("password");
//                if (password.equals(dbPassword)) {
//                    RequestDispatcher dispatcher = req.getRequestDispatcher("HomePage");
//                    dispatcher.forward(req, resp);
//                } else {
//                    RequestDispatcher dispatcher = req.getRequestDispatcher("Login.html");
//                    out.println("<h1>Wrong Password</h1>");
//                    dispatcher.include(req, resp);
//                }
//            } else {
//                RequestDispatcher dispatcher = req.getRequestDispatcher("Login.html");
//                out.println("<h1>Wrong Email</h1>");
//                dispatcher.include(req, resp);
//            }
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                if (resultSet != null) {
//                    resultSet.close();
//                }
//                if (preparedStatement != null) {
//                    preparedStatement.close();
//                }
//                if (connection != null) {
//                    connection.close();
//                }
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        }
//
//        out.println("</body>");
//        out.println("</html>");
//    }
//}





package org.jsp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class Signup extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	int id=Integer.parseInt(req.getParameter("id"));
    	String name=req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        long number=Long.parseLong(req.getParameter("number"));
        String role=req.getParameter("role");
        PrintWriter out = resp.getWriter();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/students?user=root&password=root");
            PreparedStatement ps = con.prepareStatement("INSERT INTO student_details VALUES(?,?,?,?,?,?)");
            ps.setInt(1,id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, password);
            ps.setLong(5, number);
            ps.setString(6, role);
            
            ps.executeUpdate();

            out.println("<h1>Signup Successful</h1>");
            out.println("<a href='Login.html'>Login</a>");

        } catch (java.sql.SQLIntegrityConstraintViolationException e) {
            resp.setContentType("text/html");
            out.println("<h1>That ID is already registered</h1>");
            out.println("<a href='signup.html'>Try again</a>");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}