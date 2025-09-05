package vn.iotstar.util;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import vn.iotstar.User;

import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class Email {

    private static final String FROM_EMAIL   = "nhuvong2k5@gmail.com";
    private static final String APP_PASSWORD = "idgahdodxxtwiwoo"; // 16 ký tự App Password

    private Session session() {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true"); // TLS
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        props.put("mail.smtp.auth.mechanisms", "LOGIN PLAIN");

        return Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, APP_PASSWORD);
            }
        });
    }

    public boolean sendNewPassword(User user, String newPassword) {
        try {
            Session s = session();
            MimeMessage msg = new MimeMessage(s);

            msg.setFrom(new InternetAddress(FROM_EMAIL, "Support", StandardCharsets.UTF_8.name()));
            msg.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(user.getEmail(), false));
            msg.setSubject("Mật khẩu mới của bạn", StandardCharsets.UTF_8.name());

            String body = "Chào " + user.getUserName() + ",\n\n"
                        + "Hệ thống đã đặt lại mật khẩu cho tài khoản của bạn.\n"
                        + "Mật khẩu mới: " + newPassword + "\n\n";
            msg.setText(body, StandardCharsets.UTF_8.name());

            Transport.send(msg);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
