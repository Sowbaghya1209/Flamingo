
package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.*;
import ai.bzanalytics.logistics.flamingo.model.*;
import ai.bzanalytics.logistics.flamingo.repo.StatusRepository;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import ai.bzanalytics.logistics.flamingo.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

	final private UserRepository repository;

	final private EmailService emailService;

	final private OneTimePasswordService oneTimePasswordService;

	final private StatusRepository statusRepository;

	private String generatedOtp;

	private String userEmail;

	public Object createAccount(SignUp signUp) {
		final String generatedOtp = generateOtp();
		UserAccount user = new UserAccount();
		user.setEmail(signUp.getEmail());
		user.setPassword(signUp.getPassword());
		Status unverifiedStatus = statusRepository.findByName("UNVERIFIED");
		user.setStatus(unverifiedStatus);
		repository.save(user);
		oneTimePasswordService.createOneTimePassword(user.getUserId(), generatedOtp);
		emailService.sendOtpEmail(signUp.getEmail(), generatedOtp);
		String accessToken = JwtUtil.generateJwtToken(signUp.getEmail(), Map.of("userId", user.getUserId().toString()));
		return Map.of("message", "Account created successfully. OTP sent to your email.", "accessToken", accessToken);

	}

	public String verifyOtp(OtpRequest otpRequest) {
		if (otpRequest.getOtp() != null) {
			return oneTimePasswordService.verifyOtp(otpRequest.getOtp());
		}
		return "OTP verification failed.";
	}

	public String registerUserDetails(String email, UserDetails userDetails) {
		Optional<UserAccount> optionalUser = repository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
		if (userAccount != null) {
			userAccount.setUserInfo(setUserDetailsInfo(userDetails));
			repository.save(userAccount);
			return "User registered successfully!";
		}
		return "User not found.";
	}

	public String registerBillingDetails(String email, BillingInfoDTO billingInfoDTO) {
		Optional<UserAccount> optionalUser = repository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
		if (userAccount != null) {
			userAccount.setBillingInfo(setBillingInfo(billingInfoDTO));
			userAccount.setBillingAddressInfo(setBillingAddressInfo(email, billingInfoDTO));
			repository.save(userAccount);
			return "Billing Details registered successfully!";
		}
		return "User not found.";
	}

	public String loginUser(Login login) {
		UserAccount user = repository.findByEmailAndPassword(login.getEmail(), login.getPassword());
		if (user != null) {
			return "Welcome to the dashboard";
		}
		return "User not registered";
	}

	private String generateOtp() {
		Random random = new Random();
		int otp = 100000 + random.nextInt(900000); // Generate a 6-digit Otp
		return String.valueOf(otp);
	}

	@Override
	public boolean isUserExists(String email) {
		return repository.existsByEmail(email);
	}

	public UserInfo setUserDetailsInfo(UserDetails userDetails) {
		UserInfo userInfo = new UserInfo();
		userInfo.setFirstName(userDetails.getFirstName());
		userInfo.setLastName(userDetails.getLastName());
		userInfo.getRole().setRoleName("Viewer");
		userInfo.setDepartment(null);
		return userInfo;
	}

	public BillingInfo setBillingInfo(BillingInfoDTO billingInfoDto) {
		// Create BillingInfo object
		BillingInfo billingInfo = new BillingInfo();
		// Only process if user opts to add billing information
		if (billingInfoDto.isAddBillingInfoNow()) {
			// Set basic billing details
			billingInfo.setBillingCountry(billingInfoDto.getBillingCountry());
			billingInfo.setCardNumber(billingInfoDto.getCardNo());
			billingInfo.setCardExpiryMonth(billingInfoDto.getExpirationMonth());
			billingInfo.setCardExpiryYear(billingInfoDto.getExpirationYear());
			billingInfo.setCardCVV(billingInfoDto.getSecurityCode());
			billingInfo.setCardHolderName(billingInfoDto.getCardHolderName());
			if (billingInfoDto.getPanNo() == null || billingInfoDto.getPanNo().isEmpty()) {
				throw new IllegalArgumentException("Error: PAN card number is required if you have a PAN.");
			}
			billingInfo.setPanNo(billingInfoDto.getPanNo());
			return billingInfo;
		}
		return null;
	}

	public BillingAddressInfo setBillingAddressInfo(String email, BillingInfoDTO billingInfoDTO) {
		BillingAddressInfo billingAddressInfo = new BillingAddressInfo();

		// If user opts to use the current billing address
		if (billingInfoDTO.isUseCurrentBillingAddress()) {
			Optional<UserAccount> optionalUser = repository.findByEmail(email);
			UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
			if (userAccount != null && userAccount.getUserInfo() != null) {
				billingAddressInfo.setCountry(userAccount.getOrganizationDetails().getCountry());
				billingAddressInfo.setAddressLine1(userAccount.getOrganizationDetails().getAddressLine1());
				billingAddressInfo.setAddressLine2(userAccount.getOrganizationDetails().getAddressLine2());
				billingAddressInfo.setCity(userAccount.getOrganizationDetails().getCity());
				billingAddressInfo.setState(userAccount.getOrganizationDetails().getState());
				billingAddressInfo.setPostalCode(userAccount.getOrganizationDetails().getPostalCode());
			}
		}
		else {
			// Use the new billing address provided
			billingAddressInfo.setCountry(billingInfoDTO.getNewBillingCountry());
			billingAddressInfo.setAddressLine1(billingInfoDTO.getNewBillingAddressLine1());
			billingAddressInfo.setAddressLine2(billingInfoDTO.getNewBillingAddressLine2());
			billingAddressInfo.setCity(billingInfoDTO.getNewBillingCity());
			billingAddressInfo.setState(billingInfoDTO.getNewBillingState());
			billingAddressInfo.setPostalCode(billingInfoDTO.getNewBillingPostalCode());
		}
		return billingAddressInfo;

	}

	public String registerOrganizationDetails(String email, OrganizationDetailsDTO orgDetailsDTO) {

		Optional<UserAccount> optionalUser = repository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
		// Create and set OrganizationDetails object
		if (userAccount != null) {
			OrganizationDetails organizationDetails = new OrganizationDetails();
			organizationDetails.setGSTIN(orgDetailsDTO.getGSTIN());
			organizationDetails.setCompanyName(orgDetailsDTO.getCompanyName());
			organizationDetails.setCompanyEmail(orgDetailsDTO.getCompanyEmail());
			organizationDetails.setCompanyPhNo(orgDetailsDTO.getCompanyPhNo());
			organizationDetails.setCountry(orgDetailsDTO.getCountry());
			organizationDetails.setAddressLine1(orgDetailsDTO.getAddressLine1());
			organizationDetails.setAddressLine2(orgDetailsDTO.getAddressLine2());
			organizationDetails.setCity(orgDetailsDTO.getCity());
			organizationDetails.setState(orgDetailsDTO.getState());
			organizationDetails.setPostalCode(orgDetailsDTO.getPostalCode());
			userAccount.setOrganizationDetails(organizationDetails);
			repository.save(userAccount);

			return "Organization details added";
		}
		return "No valid User found";
	}

}
