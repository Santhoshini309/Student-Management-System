package org.jsp.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addStudent")
public class AddStudent extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int sid=Integer.parseInt(req.getParameter("id"));
//		int adminId=Integer.parseInt(req.getParameter("adminId"));   QUERY STRING
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		long number=Long.parseLong(req.getParameter("number"));
		String role=req.getParameter("role");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    String url="jdbc:mysql://localhost:3306/students?user=root&password=root";
		    Connection connection=DriverManager.getConnection(url);
		    String sql="INSERT INTO student_details VALUES(?,?,?,?,?,?)";
		    PreparedStatement preparedStatement=connection.prepareStatement(sql);
		    preparedStatement.setInt(1, sid);
		    preparedStatement.setString(2, name);
		    preparedStatement.setString(3,email);
		    preparedStatement.setString(4, password);
		    preparedStatement.setLong(5, number);
		    preparedStatement.setString(6, role);
		    
		    preparedStatement.executeUpdate();
//		    resp.sendRedirect("HomePage?id=" +adminId);    QUERY STRING
		    resp.sendRedirect("HomePage");
			
		} catch (java.sql.SQLIntegrityConstraintViolationException e) {
			resp.setContentType("text/html");
			resp.getWriter().println("<h2>That ID already exists</h2><a href='addStudent.html'>Try again</a>");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
