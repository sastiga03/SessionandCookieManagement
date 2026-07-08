package com.kce.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		//HttpSession session=request.getSession();
		//String name=(String) session.getAttribute("user");
		//String pass=(String) session.getAttribute("password");
		Cookie[] c =request.getCookies();
		String user=c[0].getValue().toString();
		out.print("<html><body>");
		out.print("<b>Welcome to "+" " + "Admin page :</b>Z" + " "+ user+ "<br>"+" <br>");
		out.print("</body></html>");
		
		
		
		
	}

}
