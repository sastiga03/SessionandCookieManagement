package com.kce.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		String user=request.getParameter("username");
		String password=request.getParameter("password");
		int tofindat=user.indexOf('@');
		String name=user.substring(0,tofindat);	
		Cookie c= new Cookie("user",name);
		response.addCookie(c);
		//HttpSession session=request.getSession();
		
		//session.setAttribute("user",);
		//session.setAttribute("password", password);
		
		if(user.equalsIgnoreCase("administrator@kce.ac.in")) {
			RequestDispatcher rd= request.getRequestDispatcher("AdminServlet");
			rd.forward(request, response);
		}
		else {
			
			RequestDispatcher rd= request.getRequestDispatcher("UserServlet");
			rd.forward(request, response);
		}
	}

}
