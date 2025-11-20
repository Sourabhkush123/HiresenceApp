package hiresenceapp.controllers;

import java.io.IOException;

import javax.mail.MessagingException;

import hiresenceapp.utils.MailUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class SentRegisterOTPServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
		throws ServletException, IOException {
		HttpSession session = request.getSession();
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String role = request.getParameter("role");
		String otp = String.valueOf((int) (Math.random() * 900000) + 100000);
		session.setAttribute("regOTP", otp);
		session.setAttribute("regName", name);
		session.setAttribute("regEmail", email);
		session.setAttribute("regPassword", password);
		session.setAttribute("regRole", role);
		String appName = (String) super.getServletContext().getAttribute("appName");
		try {
			MailUtil.sendTextEmail(email, "Your OTP for " + appName + "Registion ",
					"Hi" + name + "\n\n Your OTP to complete the Registration process is" + otp);
			response.sendRedirect("register.jsp?showOtp=true");

		} catch (MessagingException ex) {
			throw new ServletException("Error in sending mail:" + ex.getMessage());
		}
	}

}
