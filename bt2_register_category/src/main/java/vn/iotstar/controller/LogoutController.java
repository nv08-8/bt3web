package vn.iotstar.controller;

import vn.iotstar.Constant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@SuppressWarnings("serial")
@WebServlet(urlPatterns = "/logout")
public class LogoutController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		handleLogout(req, resp);
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		handleLogout(req, resp);
	}

	private void handleLogout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		HttpSession session = req.getSession(false);
		if (session != null) {
			session.removeAttribute("account");
			session.invalidate();
		}

		// Xóa cookie "remember" nếu có
		Cookie[] cookies = req.getCookies();
		if (cookies != null) {
			for (Cookie c : cookies) {
				if (Constant.COOKIE_REMEMBER.equals(c.getName())) {
					c.setValue("");
					c.setMaxAge(0);
					c.setPath(req.getContextPath().isEmpty() ? "/" : req.getContextPath());
					resp.addCookie(c);
					break;
				}
			}
		}

		resp.sendRedirect(req.getContextPath() + "/login");
	}
}
