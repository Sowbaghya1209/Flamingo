package ai.bzanalytics.logistics.flamingo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

public class EmailServiceTest {

	@Mock
	private JavaMailSender emailSender;

	@InjectMocks
	private EmailService emailService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testSendOtpEmail() {
		String toEmail = "testuser@example.com";
		String otp = "123456";

		emailService.sendOtpEmail(toEmail, otp);

		SimpleMailMessage expectedMessage = new SimpleMailMessage();
		expectedMessage.setTo(toEmail);
		expectedMessage.setSubject("Your OTP Code");
		expectedMessage.setText("Your OTP code is: " + otp);

		verify(emailSender, times(1)).send(expectedMessage);
	}

	@Test
	void testSendPasswordEmail() {
		String toEmail = "testuser@example.com";
		String password = "newpassword123";

		emailService.sendPasswordEmail(toEmail, password);

		SimpleMailMessage expectedMessage = new SimpleMailMessage();
		expectedMessage.setTo(toEmail);
		expectedMessage.setSubject("Your Auto-Generated Password");
		expectedMessage.setText("Dear User,\n\nYour new password is: " + password
				+ "\n\nPlease change it after logging in for security reasons.");

		verify(emailSender, times(1)).send(expectedMessage);
	}

	@Test
	void testSendPasswordEmailHandlesException() {
		String toEmail = "testuser@example.com";
		String password = "newpassword123";

		Mockito.doThrow(new RuntimeException("SMTP server not reachable"))
			.when(emailSender)
			.send(Mockito.any(SimpleMailMessage.class));

		emailService.sendPasswordEmail(toEmail, password);

		verify(emailSender, times(1)).send(Mockito.any(SimpleMailMessage.class));
	}

}
