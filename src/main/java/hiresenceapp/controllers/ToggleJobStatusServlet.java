package hiresenceapp.controllers;

import java.io.IOException;

import hiresenceapp.dao.JobDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ToggleJobStatusServlet extends HttpServlet {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession(false);
		 if(session==null || session.getAttribute("userId")==null ||!"employer".equals((String)session.getAttribute("userRole"))) {
			  response.sendRedirect("login.jsp");
			  return ;
		  }
		 int jobId=Integer.parseInt(request.getParameter("jobId"));
		 try {
			 JobDao.toggleJobStatus(jobId);
			 response.sendRedirect("EmployerDashboardServlet?success=1");
		 }catch(Exception ex) {
			 ex.printStackTrace();
			 response.sendRedirect("EmployerDashboardServlet?error=1");
		 }
	
	}

	
}
