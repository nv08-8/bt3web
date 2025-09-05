package vn.iotstar.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.User;
import vn.iotstar.service.UserService;
import vn.iotstar.service.UserServiceImpl;
import vn.iotstar.util.Email;
import java.io.IOException;
import java.security.SecureRandom;

@SuppressWarnings("serial")
@WebServlet(urlPatterns = "/forgotpass")
public class ForgotPassController extends HttpServlet {
	private final UserService userService = new UserServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.getRequestDispatcher("/views/forgotpass.jsp").forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		resp.setCharacterEncoding("UTF-8");
		resp.setContentType("text/html; charset=UTF-8");

		String username = req.getParameter("username") == null ? "" : req.getParameter("username").trim();
		String email = req.getParameter("email") == null ? "" : req.getParameter("email").trim();

		username = username == null ? "" : username.trim();
		email = email == null ? "" : email.trim();

		User user = userService.FindByUserName(username);

		if (user == null) {
			req.setAttribute("error", "Tài khoản không tồn tại.");
		} else {
			String emailDb = user.getEmail() == null ? "" : user.getEmail().trim(); // TRIM từ DB
			if (!email.equalsIgnoreCase(emailDb)) {
				req.setAttribute("error", "Email không khớp với tài khoản.");
			} else {
				String newPassword = generateNumericPassword(4);

				boolean updated = userService.updatePassword(username, newPassword);
				if (!updated) {
					req.setAttribute("error", "Không cập nhật được mật khẩu. Vui lòng thử lại.");
					req.getRequestDispatcher("/views/forgotpass.jsp").forward(req, resp);
					return;
				}
				Email sm = new Email();
				boolean sent = sm.sendNewPassword(user, newPassword);
				if (sent) {
					req.setAttribute("message", "Vui lòng kiểm tra email để nhận mật khẩu mới nhé!");
				} else {
					req.setAttribute("error", "Lỗi gửi mail! Vui lòng thử lại.");
				}
			}
		}

		req.getRequestDispatcher("/views/forgotpass.jsp").forward(req, resp);
	}

	private String generateNumericPassword(int len) {
		SecureRandom rnd = new SecureRandom();
		StringBuilder sb = new StringBuilder(len);
		for (int i = 0; i < len; i++)
			sb.append(rnd.nextInt(10)); 
		return sb.toString();
	}
}