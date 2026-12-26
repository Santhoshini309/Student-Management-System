//package org.jsp.servlet;
//import java.io.IOException;
//import java.io.PrintWriter;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/addStudentFrontend")
//public class AddStudentFrontend extends HttpServlet{
//	@Override
//	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		PrintWriter out=resp.getWriter();
//		int adminId=Integer.parseInt(req.getParameter("adminId"));
//		out.println("<html>");
//		out.println("<body>");
//		out.println(
//			"<form action='addStudent' method='post'>"
//				+ "        Id:<input type='number' name='id' value='1001'>"
//				+ "        <br>"
//				+ "        Name:<input type='text' name='name' value='Jai@gmail.com'>"
//				+ "        <br>"
//				+ "        Email:<input type='email' name='email' value='jai@gmail.com'>"
//				+ "        <br>"
//				+ "        Password:<input type='password' name='password' value='jai'>"
//				+ "        <br>"
//				+ "        Number:<input type='tel' name='number' value='9999988888'>"
//				+ "        <br>"
//				+ "        :<input type='hidden' name='role' value='Student'>"
//				+ "        <br>"
//				+ "        :<input type='hidden' name='adminId' value='"+ adminId+"'>"
//				+ "        <br>"
//				+ "        <button>Add Student</button>"
//			+ "</form>");
//		out.println("</body>");
//		out.println("</html>");
//	}
//
//}
