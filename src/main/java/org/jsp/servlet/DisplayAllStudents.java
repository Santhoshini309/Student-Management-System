package org.jsp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/displayAll")
public class DisplayAllStudents extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out=resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/students?user=root&password=root";
			Connection connection=DriverManager.getConnection(url);
			Statement statement=connection.createStatement();
			String sql="SELECT * FROM student_details WHERE role='student'";
			ResultSet set=statement.executeQuery(sql);
			if(set.next()) {
				out.println("<h1>Students</h1>");
				out.println("<a href='HomePage'><button>HomePage</button></a>");
				do {
					int id=set.getInt("id");
					String name=set.getString("name");
					String email=set.getString("email");
					long number=set.getLong("number");
					String role=set.getString("role");
					
					out.println("<h5>Id="+ id +",Name="+ Html.escape(name) +",Email="+ Html.escape(email) +",Number="+ number +",Role="+ Html.escape(role) +
							"<a href='deleteStudent?id="+ id +"'><button>Delete</button></a> <a href='updateStudent?id="+ id +"'><button>Update</button></a></h5>");
					
				} while (set.next());
			}
			else {
				out.println("<h1>No Student Found</h1>");
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		out.println("</body>");
		out.println("</html>");
	}

}
