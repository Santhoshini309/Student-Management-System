package org.jsp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        PrintWriter out = resp.getWriter();
        
        out.println("<html>");
		out.println("<body>");
		Connection connection=null;
		PreparedStatement preparedStatement=null;
		ResultSet resultSet=null;
        
        
            try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			
            String url="jdbc:mysql://localhost:3306/students?user=root&password=root";
		    connection = DriverManager.getConnection(url);
            String sql="SELECT * FROM student_details WHERE email=?";
            preparedStatement=connection.prepareStatement(sql);
		    preparedStatement.setString(1, email);
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                String dbPassword = resultSet.getString("password");
                if (password.equals(dbPassword)) {
                	int id=resultSet.getInt("id");
                	String name=resultSet.getString("name");
                	long number=resultSet.getLong("number");
                	String role=resultSet.getString("role");
                	
                	HttpSession session=req.getSession();
                	session.setAttribute("id", id);
                	session.setAttribute("name", name);
                	session.setAttribute("email", email);
                	session.setAttribute("number", number);
                	session.setAttribute("role", role);
                	
                	resp.sendRedirect("HomePage");
                	
//                	resp.sendRedirect("HomePage?id="+id+"&name="+name);             QUERY STRING
                	
//                    RequestDispatcher rd =req.getRequestDispatcher("HomePage");
//                    rd.forward(req, resp);
                	
//                	resp.sendRedirect("HomePage");
//                	resp.sendRedirect("https://www.google.com");
            
                } else {
                    out.println("<h1>Wrong Password</h1>");
                    RequestDispatcher rd =req.getRequestDispatcher("Login.html");
                    rd.include(req, resp);
                }
            } else {
                out.println("<h1>Wrong Email</h1>");
                RequestDispatcher rd = req.getRequestDispatcher("Login.html");
                rd.include(req, resp);
            }
            }
            catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            finally {
            	try {
            	if(resultSet!=null) {
                      resultSet.close();
				}
            	if(preparedStatement!=null) {
            		preparedStatement.close();
            	}
            	if(connection!=null) {
            		connection.close();
            	}
            	}
            	catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
            	out.println("</body>");
            	out.println("</html>");
            	}
            	
            }
            
}








//package org.jsp.servlet;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/login")
//public class Login extends HttpServlet {
//
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        String email = req.getParameter("email");
//        String password = req.getParameter("password");
//
//        PrintWriter out = resp.getWriter();
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            Connection con = DriverManager.getConnection(
//                    "jdbc:mysql://localhost:3306/students?user=root&password=root");
//
//            PreparedStatement ps = con.prepareStatement(
//                    "SELECT * FROM student_details WHERE email=?");
//
//            ps.setString(1, email);
//
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//
//                if (password.equals(rs.getString("password"))) {
//
//                    resp.sendRedirect("HomePage");
//
//                } else {
//
//                    out.println("<h1>Wrong Password</h1>");
//                }
//
//            } else {
//
//                out.println("<h1>Wrong Email</h1>");
//            }
//
//            rs.close();
//            ps.close();
//            con.close();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
//
