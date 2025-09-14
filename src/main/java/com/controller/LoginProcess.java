package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.UserDAO;
import com.vo.UserVO;

@WebServlet("/loginProcess.do")
public class LoginProcess extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		
		System.out.println("Debug> LoginProcess:doPost() is called...");

		System.out.println("Debug> request.getParameter(\"id\") : " + request.getParameter("id"));
		System.out.println("Debug> request.getParameter(\"password\") : " + request.getParameter("password"));
		
		HttpSession session = request.getSession();
		
		UserVO userVO = new UserVO(request.getParameter("id") == null ? "" : request.getParameter("id"),
				request.getParameter("password") == null ? "" : request.getParameter("password"));

		// loginProcess.do : 정상적인 Form 요청으로 넘어온 거라면
		if (isRequestViaForm(userVO)) {
			System.out.println("Debug> isRequestViaForm : OK");
			
			if (session.getAttribute("id") != null)
				session.removeAttribute("id");
			
			System.out.println("Debug> session.getAttribute(id) : " + session.getAttribute("id"));
				
			userVO = UserDAO.login(userVO);
				
			if (userVO.isLoginValid()) {
				session.setAttribute("id", userVO.getId());
				session.setAttribute("password", userVO.getPassword());
			}
			else
				System.out.println("Debug> Invalid Login try (Wrong Password)...");
		}
		else
			System.out.println("Debug> isRequestViaForm : NO");
		
		System.out.println("Debug> Before calling main.do...");
		
//		response.sendRedirect("main.do");
		response.sendRedirect(request.getContextPath());
		
		//request.getRequestDispatcher("main.do").forward(request, response);
	}
	
	boolean isRequestViaForm(UserVO userVO) {
		
		// Form을 통한 정상적인 요청
		if (userVO.getId().length() == 0 || userVO.getPassword().length() == 0)
				return false;

		return true;
	}
}