package hiresenceapp.controllers;

import java.io.IOException;

import hiresenceapp.dao.ApplicationDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class UpdateApplicationStatusServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null
                || !"employer".equals(session.getAttribute("userRole"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            int appId = Integer.parseInt(request.getParameter("appId"));
            int jobId = Integer.parseInt(request.getParameter("jobId"));
            String status = request.getParameter("status");

            ApplicationDao.updateApplicationStatus(appId, status);

            response.sendRedirect("ViewApplicantServlet?jobId=" + jobId + "&status=" + status + "&success=1");

        } catch (Exception ex) {
            ex.printStackTrace();
            response.sendRedirect("ViewApplicantServlet?error=1");
        }
    }
}
