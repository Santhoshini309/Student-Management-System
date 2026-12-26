package org.jsp.servlet;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/HomePage")
public class HomePage extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        QUERY STRING
//        int id=Integer.parseInt(req.getParameter("id"));
//        String name=req.getParameter("name");
    	
        PrintWriter out = resp.getWriter();
//    	HTTP SESSION
        HttpSession session=req.getSession();
        String name= (String) session.getAttribute("name");
        out.println("<html>");
        out.println("<body>");

        out.println("<div align='center'>");

        out.println("<h1>Welcome to Admin HomePage</h1>");
        out.println("<h4>Hello....."+name+"</h4>");
//      out.println("<a href='addStudentFrontend?adminId="+id+"'><button>Add Student</button></a>");    query string
        out.println("<a href='profile'><button>Profile</button></a>");
        out.println("<a href='addStudent.html'><button>Add Student</button></a>");
        out.println("<a href='displayAll'><button>Display All</button></a>");
        
//        // Find Student 
        out.println("<a href='findStudent.html'><button>Find Student</button></a>"); 
        out.println("<br><br>"); 
//        // Update Student 
//        out.println("<a href='updateStudent.html'><button>Update Student</button></a>"); 
//        out.println("<br><br>"); 
//        // Remove Student 
//        out.println("<a href='RemoveStudent.html'><button>Remove Student</button></a>");
//        out.println("<br><br>"); 
//        // Logout 
//        out.println("<a href='logout'><button>Logout</button></a>");
        
        out.println("</body>");
        out.println("</html>");
    }
}