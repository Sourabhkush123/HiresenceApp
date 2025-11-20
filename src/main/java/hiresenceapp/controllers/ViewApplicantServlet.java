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

import hiresenceapp.dao.ApplicationDao;
import hiresenceapp.dao.JobDao;
import hiresenceapp.pojo.ApplicationPojo;
import hiresenceapp.pojo.JobPojo;

public class ViewApplicantServlet extends HttpServlet {
	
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
	  try {
		  int jobId=Integer.parseInt(request.getParameter("jobId"));
		 
		  String status=request.getParameter("status")!=null?request.getParameter("status"):"applied";
		  
		  //fetch job details
		  JobPojo job=JobDao.getJobById(jobId);
		  System.out.println("view applicantd jobId: "+jobId);
		  System.out.println("view applicant status"+status);
		  if(job==null) {
			  response.sendRedirect("EmployerDashboardServlet?error=InvalidJob");
			  return ;
		  }
		  List<ApplicationPojo>list=ApplicationDao.getApplicationsByJobAndStatus(jobId, status);
		 
		  request.setAttribute("job", job);
		  request.setAttribute("applicants", list);
		  request.setAttribute("status", status);
		
		 
		  RequestDispatcher rd=request.getRequestDispatcher("viewApplicants.jsp");
		  rd.forward(request, response);
	  }catch(Exception ex) {
		  throw new ServletException("Unable to fetch applicants or job details");
		  
	  }
	
	}

	

}
