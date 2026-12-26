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
import javax.servlet.http.HttpSession;

@WebServlet("/updateStudent")
public class Update extends HttpServlet {

	private static final String URL = "jdbc:mysql://localhost:3306/students?user=root&password=root";

	// Shows the edit form for one student
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			try (Connection connection = DriverManager.getConnection(URL);
					PreparedStatement statement = connection.prepareStatement("SELECT * FROM student_details WHERE id=?")) {
				statement.setInt(1, id);
				ResultSet set = statement.executeQuery();
				PrintWriter out = resp.getWriter();
				out.println("<html><body>");
				if (set.next()) {
					out.println("<h2>Update Student</h2>");
					out.println("<form action='updateStudent' method='post'>");
					out.println("<input type='hidden' name='id' value='" + id + "'>");
					out.println("Name : <input type='text' name='name' value='" + Html.escape(set.getString("name")) + "' required><br><br>");
					out.println("Email : <input type='email' name='email' value='" + Html.escape(set.getString("email")) + "' required><br><br>");
					out.println("New Password : <input type='password' name='password' placeholder='leave blank to keep'><br><br>");
					out.println("Number : <input type='tel' name='number' value='" + set.getLong("number") + "' pattern='[0-9]{1,15}' required><br><br>");
					out.println("Role : <input type='text' name='role' value='" + Html.escape(set.getString("role")) + "' required><br><br>");
					out.println("<button>Update</button>");
					out.println("</form>");
				} else {
					out.println("<h2>Student Not Found!</h2>");
				}
				out.println("<a href='displayAll'><button>Back</button></a>");
				out.println("</body></html>");
			}
		} catch (ClassNotFoundException | SQLException e) {
			throw new ServletException(e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		long number = Long.parseLong(req.getParameter("number"));
		String role = req.getParameter("role");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			// a blank password keeps the existing one
			String sql = "UPDATE student_details SET name=?, email=?, password=COALESCE(NULLIF(?, ''), password), number=?, role=? WHERE id=?";
			try (Connection connection = DriverManager.getConnection(URL);
					PreparedStatement statement = connection.prepareStatement(sql)) {
				statement.setString(1, name);
				statement.setString(2, email);
				statement.setString(3, password);
				statement.setLong(4, number);
				statement.setString(5, role);
				statement.setInt(6, id);
				statement.executeUpdate();
			}
		} catch (ClassNotFoundException | SQLException e) {
			throw new ServletException(e);
		}

		// change the session only when users edit their own profile
		HttpSession session = req.getSession();
		if (Integer.valueOf(id).equals(session.getAttribute("id"))) {
			session.setAttribute("name", name);
			session.setAttribute("email", email);
			session.setAttribute("number", number);
			session.setAttribute("role", role);
			resp.sendRedirect("HomePage");
		} else {
			resp.sendRedirect("displayAll");
		}
	}
}
