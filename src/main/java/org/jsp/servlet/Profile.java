package org.jsp.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/profile")
public class Profile extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession();
		int id=(int) session.getAttribute("id");
		String name=(String) session.getAttribute("name");
		String email=(String) session.getAttribute("email");
		long number=(long) session.getAttribute("number");
		String role=(String) session.getAttribute("role");
		
		PrintWriter out=resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		out.println("<form action='updateStudent' method='post'>");
		out.println("<input type='hidden' name='id' value='"+id+"'>");
		out.println("<br>");
		out.println("Name : <input type='text' name='name' value='" + Html.escape(name) +"'>");
		out.println("<br>");
		out.println("Email : <input type='email' name='email' value='" + Html.escape(email) +"'>");
		out.println("<br>");
		out.println("New Password : <input type='password' name='password' placeholder='leave blank to keep'>");
		out.println("<br>");
		out.println("Number : <input type='tel' name='number' value='" + number +"'>");
		out.println("<br>");
		out.println("Role : <input type='text' name='role' value='" + Html.escape(role) +"'>");
		out.println("<br>");
		out.println("<br>");
		out.println("<button>Update</button>");
		out.println("</form>");
		out.println("<a href='delete?id=" + id + "'><button>Delete</button></a>");
		out.println("</body>");
		out.println("</html>");
	}
}
