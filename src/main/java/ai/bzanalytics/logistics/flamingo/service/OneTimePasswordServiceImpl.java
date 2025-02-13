package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.model.OneTimePassword;
import ai.bzanalytics.logistics.flamingo.model.Status;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.repo.OneTimePasswordRepository;
import ai.bzanalytics.logistics.flamingo.repo.StatusRepository;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OneTimePasswordServiceImpl implements OneTimePasswordService {


	final private OneTimePasswordRepository oneTimePasswordRepository;


	final private UserRepository userRepository;


	final private StatusRepository statusRepository;


	public boolean createOneTimePassword(UUID id, String oneTimePassword) {

		try {

			OneTimePassword otp = OneTimePassword.builder()
					.userId(id)
					.otp(oneTimePassword)
					.registeredOn(new Timestamp(System.currentTimeMillis()))
					.status(false)
					.build();
			oneTimePasswordRepository.save(otp);
			return true;
		}
		catch (Exception e) {
			return false;
		}
	}

	public String verifyOtp(String otp) {
		// Retrieve the OTP record by the OTP value
		OneTimePassword otpRecord = oneTimePasswordRepository.findByOtp(otp);
		if (otpRecord == null) {
			return "Error: OTP not found.";
		}
		long otpValidityPeriod = 10 * 60 * 1000; // 10 minutes in milliseconds
		long timeElapsed = System.currentTimeMillis() - otpRecord.getRegisteredOn().getTime();
		if (timeElapsed > otpValidityPeriod) {
			return "Error: OTP has expired.";
		}
		if (otpRecord.getStatus()) {
			return "Error: Invalid OTP";
		}
		// Mark the OTP as verified
		otpRecord.setStatus(true);
		oneTimePasswordRepository.save(otpRecord);
		Optional<UserAccount> optionalUser =  userRepository.findByUserId(otpRecord.getUserId());
		UserAccount user = optionalUser.orElseThrow(() -> new RuntimeException("OTP not found"));
		if (user != null) {
			Status verifiedStatus = statusRepository.findByName("VERIFIED");
			user.setStatus(verifiedStatus);
			userRepository.save(user);
			return "OTP verified successfully!";
		}
		else {
			return "Error: User not found.";
		}

	}

}