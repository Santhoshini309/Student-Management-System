package org.jsp.servlet;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

// Pages below need a logged-in user
@WebFilter(urlPatterns = { "/HomePage", "/profile", "/displayAll", "/addStudent", "/addStudent.html", "/findStudent",
		"/findStudent.html", "/updateStudent", "/updateStudent.html", "/deleteStudent", "/delete" })
public class LoginFilter implements Filter {
	public void init(FilterConfig config) {
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpSession session = ((HttpServletRequest) request).getSession(false);
		if (session == null || session.getAttribute("id") == null) {
			((HttpServletResponse) response).sendRedirect("Login.html");
			return;
		}
		chain.doFilter(request, response);
	}

	public void destroy() {
	}
}
