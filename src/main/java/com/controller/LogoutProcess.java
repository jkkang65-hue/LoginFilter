package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logoutProcess.do")
public class LogoutProcess extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession();
		
		if (session.getAttribute("id") != null) {
			session.removeAttribute("id");
			
			System.out.println("Debug> id is cleared...");
		}
		
		//response.sendRedirect("login_form.jsp");
		// 아래를 사용하면 URL에는 /logoutProcess.do 가 그대로 표기됨
		//request.getRequestDispatcher("login_form.jsp").forward(request, response);
		//request.getRequestDispatcher("main.do").forward(request, response);
		System.out.println("Debug> Context Path : " + request.getContextPath());
		
		response.sendRedirect(request.getContextPath());
	}
}