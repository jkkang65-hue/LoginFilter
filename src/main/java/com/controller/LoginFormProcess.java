package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//@WebServlet("/loginFormProcess.do")
public class LoginFormProcess extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		System.out.println("Debug> LoginFormProcess().doPost is called...");
		
		//response.sendRedirect("login_form.jsp");
		request.getRequestDispatcher("login_form.jsp").forward(request, response);
	}
}