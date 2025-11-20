package hiresenceapp.controllers;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import hiresenceapp.dao.JobDao;
import hiresenceapp.dao.UserDao;
import hiresenceapp.pojo.JobPojo;
import hiresenceapp.pojo.UserPojo;

public class AdminPanelServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession(false);
		if(session==null || session.getAttribute("userId")==null || !"admin".equals((String)session.getAttribute("userRole"))) {
			response.sendRedirect("login.jsp");
			return;
		}
		String search=request.getParameter("search");
		String role=request.getParameter("role");
		String status=request.getParameter("status");
		
		try {
			List<UserPojo> user=UserDao.getFilteredUsers(search, role, status);
			List<JobPojo> job=JobDao.getAllJobsWithEmployerAndApplicantCount();
			request.setAttribute("user", user);
			request.setAttribute("job", job);
			
			RequestDispatcher rd=request.getRequestDispatcher("adminPanel.jsp");
			rd.forward(request, response);
		
		}catch(Exception ex) {
			ex.printStackTrace();
			response.sendRedirect("error.jsp");
		}
	}

	
}
