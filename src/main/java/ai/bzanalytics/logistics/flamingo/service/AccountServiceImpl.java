package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.*;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.*;
import ai.bzanalytics.logistics.flamingo.repo.OrganizationDetailsRepository;
import ai.bzanalytics.logistics.flamingo.repo.RoleRepository;
import ai.bzanalytics.logistics.flamingo.repo.StatusRepository;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import ai.bzanalytics.logistics.flamingo.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

	private final UserRepository repository;

	private final EmailService emailService;

	private final OneTimePasswordService oneTimePasswordService;

	private final StatusRepository statusRepository;

	private String generatedOtp;

	private String userEmail;

	final private RoleRepository rolePermissionRepository;

	final private OrganizationDetailsRepository detailsRepository;

	public Object createAccount(SignUp signUp) {
		final String generatedOtp = generateOtp();
		UserAccount user = new UserAccount();
		user.setEmail(signUp.getEmail());
		user.setPassword(signUp.getPassword());
		Status unverifiedStatus = statusRepository.findByName("UNVERIFIED");
		System.out.println("unverifiedStatus"  +unverifiedStatus);
		user.setStatus(unverifiedStatus);
		user.setFirstName(signUp.getFirstName());
		user.setLastName(signUp.getLastName());

	RolePermission role = rolePermissionRepository.findByRoleName("Viewer")
		.orElseThrow(() -> new RuntimeException("Role not found"));
	System.out.println("Role "  +role.getRoleName());

		user.setRole(role);
		user.setDepartment("");
		System.out.println("user "  +user.toString());
		user = repository.save(user);
		repository.flush();
		if (user.getUserId() != null) {
			oneTimePasswordService.createOneTimePassword(user.getUserId(), generatedOtp);
			System.out.println("Print " + user.getUserId());

		}
		emailService.sendOtpEmail(signUp.getEmail(), generatedOtp);
		String accessToken = JwtUtil.generateJwtToken(signUp.getEmail(),
				Map.of("userId", user.getUserId().toString(), "orgId", " "));
		return Map.of("message", "Account created successfully. OTP sent to your email.", "accessToken", accessToken);

	}

	public String verifyOtp(OtpRequest otpRequest) {
		if (otpRequest.getOtp() != null) {
			return oneTimePasswordService.verifyOtp(otpRequest.getOtp());
		}
		return "OTP verification failed.";
	}

	public Object registerOrganizationDetails(UUID userId, OrganizationDetailsDTO orgDetailsDTO) {
		UserAccount user = repository.findByUserId(userId).orElseThrow(() -> new RuntimeException("User not found"));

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
		organizationDetails = detailsRepository.save(organizationDetails);
		user.setOrganizationDetails(organizationDetails);
		repository.save(user);
		String updatedAccessToken = JwtUtil.generateJwtToken(user.getEmail(),
				Map.of("userId", userId.toString(), "orgId", organizationDetails.getId().toString()));
		return Map.of("message", "Organization details registered successfully.", "accessToken", updatedAccessToken);

	}

	public String registerBillingDetails(Long orgId, BillingInfoDTO billingInfoDTO) {
		OrganizationDetails organizationDetails = detailsRepository.findById(orgId)
			.orElseThrow(() -> new RuntimeException("Organization not found"));
		organizationDetails.setBillingInfo(setBillingInfo(billingInfoDTO));
		organizationDetails.setBillingAddressInfo(setBillingAddressInfo(organizationDetails, billingInfoDTO));
		detailsRepository.save(organizationDetails);
		return "Billing Details registered successfully!";
	}

	public Object loginUser(Login login) {
		UserAccount user = repository.findByEmailAndPassword(login.getEmail(), login.getPassword());
		if (user != null) {

			String accessToken = JwtUtil.generateJwtToken(login.getEmail(),
					Map.of("userId", user.getUserId().toString(), "orgId", " "));
			return Map.of("message", "User logged in successfully.", "accessToken", accessToken);


		}
		throw new NotFoundException("Error: User not registered.");
	}

	public String generateOtp() {
		Random random = new Random();
		int otp = 100000 + random.nextInt(900000);
		return String.valueOf(otp);
	}

	@Override
	public boolean isUserExists(String email) {
		return repository.existsByEmail(email);
	}

	public BillingInfo setBillingInfo(BillingInfoDTO billingInfoDto) {
		if (!billingInfoDto.isAddBillingInfoNow()) {
			return null;
		}
		BillingInfo billingInfo = new BillingInfo();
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

	public BillingAddressInfo setBillingAddressInfo(OrganizationDetails organizationDetails,
			BillingInfoDTO billingAddressDTO) {
		BillingAddressInfo billingAddressInfo = new BillingAddressInfo();
		if (billingAddressDTO.isUseCurrentBillingAddress()) {
			billingAddressInfo.setCountry(organizationDetails.getCountry());
			billingAddressInfo.setAddressLine1(organizationDetails.getAddressLine1());
			billingAddressInfo.setAddressLine2(organizationDetails.getAddressLine2());
			billingAddressInfo.setCity(organizationDetails.getCity());
			billingAddressInfo.setState(organizationDetails.getState());
			billingAddressInfo.setPostalCode(organizationDetails.getPostalCode());
		}
		else {
			billingAddressInfo.setCountry(billingAddressDTO.getNewBillingCountry());
			billingAddressInfo.setAddressLine1(billingAddressDTO.getNewBillingAddressLine1());
			billingAddressInfo.setAddressLine2(billingAddressDTO.getNewBillingAddressLine2());
			billingAddressInfo.setCity(billingAddressDTO.getNewBillingCity());
			billingAddressInfo.setState(billingAddressDTO.getNewBillingState());
			billingAddressInfo.setPostalCode(billingAddressDTO.getNewBillingPostalCode());
		}
		return billingAddressInfo;
	}

}
