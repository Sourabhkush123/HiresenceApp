package hiresenceapp.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import hiresenceapp.dao.JobDao;


public class RemoveJobServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession(false);
		if(session==null || session.getAttribute("userId")==null || !"admin".equals((String)session.getAttribute("userRole"))) {
			response.sendRedirect("login.jsp");
			return;
		}
		 int jobId=Integer.parseInt(request.getParameter("jobId"));
		
		 try {
			boolean result= JobDao.deleteJob(jobId);
			System.out.println(result);
			 response.sendRedirect("AdminPanelServlet?success=1");
		 }catch(Exception ex) {
			 ex.printStackTrace();
			 response.sendRedirect("AdminPanelServlet?error=1");
		 }
		
	}

}
