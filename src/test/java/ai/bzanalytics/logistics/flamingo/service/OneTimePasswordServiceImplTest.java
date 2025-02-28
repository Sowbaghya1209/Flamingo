package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.OneTimePassword;
import ai.bzanalytics.logistics.flamingo.model.Status;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.repo.OneTimePasswordRepository;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import ai.bzanalytics.logistics.flamingo.repo.StatusRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.sql.Timestamp;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class OneTimePasswordServiceImplTest {

	@Mock
	private OneTimePasswordRepository oneTimePasswordRepository;

	@Mock
	private UserRepository userRepository;

	@Mock
	private StatusRepository statusRepository;

	@InjectMocks
	private OneTimePasswordServiceImpl otpService;

	private UUID userId;

	private String otp;

	private OneTimePassword otpRecord;

	private UserAccount userAccount;

	private Status status;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		userId = UUID.randomUUID();
		otp = "123456";
		otpRecord = OneTimePassword.builder()
			.userId(userId)
			.otp(otp)
			.registeredOn(new Timestamp(System.currentTimeMillis()))
			.status(false)
			.build();
		userAccount = new UserAccount();
		userAccount.setUserId(userId);
		status = new Status();
		status.setName("VERIFIED");
	}

	@Test
	void testCreateOneTimePassword_Success() {

		when(oneTimePasswordRepository.save(any(OneTimePassword.class))).thenReturn(otpRecord);

		boolean result = otpService.createOneTimePassword(userId, otp);

		assertTrue(result);
		verify(oneTimePasswordRepository, times(1)).save(any(OneTimePassword.class));
	}

	@Test
	void testCreateOneTimePassword_Failure() {

		when(oneTimePasswordRepository.save(any(OneTimePassword.class)))
			.thenThrow(new RuntimeException("Database error"));

		boolean result = otpService.createOneTimePassword(userId, otp);

		assertFalse(result);
	}

	@Test
	void testVerifyOtp_Success() {

		when(oneTimePasswordRepository.findByOtp(otp)).thenReturn(otpRecord);
		when(userRepository.findByUserId(userId)).thenReturn(Optional.of(userAccount));
		when(statusRepository.findByName("VERIFIED")).thenReturn(status);

		String result = otpService.verifyOtp(otp);

		assertEquals("OTP verified successfully!", result);
		verify(oneTimePasswordRepository, times(1)).save(otpRecord);
		verify(userRepository, times(1)).save(userAccount);
	}

	@Test
	void testVerifyOtp_OTPNotFound() {

		when(oneTimePasswordRepository.findByOtp(otp)).thenReturn(null);


		assertThrows(NotFoundException.class, () -> {
			otpService.verifyOtp(otp);
		});

	}

	@Test
	void testVerifyOtp_OTPExpired() {

		long expiredTimestamp = System.currentTimeMillis() - (11 * 60 * 1000);
		otpRecord.setRegisteredOn(new Timestamp(expiredTimestamp));
		when(oneTimePasswordRepository.findByOtp(otp)).thenReturn(otpRecord);


		assertThrows(NotFoundException.class, () -> {
			otpService.verifyOtp(otp);
		});


	}

	@Test
	void testVerifyOtp_AlreadyUsed() {

		otpRecord.setStatus(true);
		when(oneTimePasswordRepository.findByOtp(otp)).thenReturn(otpRecord);

		assertThrows(NotFoundException.class, () -> {
			otpService.verifyOtp(otp);
		});

	}

	@Test
	void testVerifyOtp_UserNotFound() {

		when(oneTimePasswordRepository.findByOtp(otp)).thenReturn(otpRecord);
		when(userRepository.findByUserId(userId)).thenReturn(Optional.empty());
		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			otpService.verifyOtp(otp);
		});
		assertEquals("OTP not found", exception.getMessage());
	}

}
