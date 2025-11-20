package hiresenceapp.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import hiresenceapp.dao.JobDao;
import hiresenceapp.dao.UserDao;


public class BlockUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession(false);
		if(session==null || session.getAttribute("userId")==null || !"admin".equals((String)session.getAttribute("userRole"))) {
			response.sendRedirect("login.jsp");
			return;
		}
		
	     int userId=Integer.parseInt(request.getParameter("userId"));
		String status=request.getParameter("status");
		
		try {
			 UserDao.updateStatus(userId, status);
			 response.sendRedirect("AdminPanelServlet?success=1");
		 }catch(Exception ex) {
			 ex.printStackTrace();
			 response.sendRedirect("AdminPanelServlet?error=1");
		 }
	
	}

	

}
