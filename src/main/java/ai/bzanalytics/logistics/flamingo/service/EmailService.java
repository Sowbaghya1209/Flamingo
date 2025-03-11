package ai.bzanalytics.logistics.flamingo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

	private final JavaMailSender emailSender;

	public void sendOtpEmail(String to, String otp) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(to);
		message.setSubject("Your OTP Code");
		message.setText("Your OTP code is: " + otp);
		emailSender.send(message);
	}

	public void sendPasswordEmail(String toEmail, String password) {
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(toEmail);
			message.setSubject("Your Auto-Generated Password");
			message.setText("Dear User,\n\nYour new password is: " + password
					+ "\n\nPlease change it after logging in for security reasons.");

			emailSender.send(message);
			System.out.println("Email sent successfully to: " + toEmail);
		}
		catch (Exception e) {
			System.out.println("Error sending email: " + e.getMessage());
		}
	}

}
