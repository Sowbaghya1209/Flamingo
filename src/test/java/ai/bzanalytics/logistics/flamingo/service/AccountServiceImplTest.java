package ai.bzanalytics.logistics.flamingo.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import ai.bzanalytics.logistics.flamingo.dto.*;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.OrganizationDetails;
import ai.bzanalytics.logistics.flamingo.model.RolePermission;
import ai.bzanalytics.logistics.flamingo.model.Status;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.repo.OrganizationDetailsRepository;
import ai.bzanalytics.logistics.flamingo.repo.RoleRepository;
import ai.bzanalytics.logistics.flamingo.repo.StatusRepository;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import ai.bzanalytics.logistics.flamingo.utils.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;
import java.util.Map;
import java.util.UUID;

class AccountServiceImplTest {

	@Mock
	private UserRepository repository;

	@Mock
	private EmailService emailService;

	@Mock
	private OneTimePasswordService oneTimePasswordService;

	@Mock
	private StatusRepository statusRepository;

	@Mock
	private RoleRepository rolePermissionRepository;

	@Mock
	private OrganizationDetailsRepository detailsRepository;

	@InjectMocks
	private AccountServiceImpl accountService;

	private SignUp signUp;

	private OtpRequest otpRequest;

	private OrganizationDetailsDTO orgDetailsDTO;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		signUp = new SignUp();
		signUp.setEmail("testuser@example.com");
		signUp.setPassword("Password123");
		signUp.setFirstName("Test");
		signUp.setLastName("User");

		otpRequest = new OtpRequest(UUID.randomUUID(), "123456");

		orgDetailsDTO = new OrganizationDetailsDTO();
		orgDetailsDTO.setGSTIN("12345");
		orgDetailsDTO.setCompanyName("Test Company");
		orgDetailsDTO.setCompanyEmail("company@example.com");
	}

	@Test
	void testCreateAccount_Success() {
		Status unverifiedStatus = new Status();
		unverifiedStatus.setName("UNVERIFIED");

		RolePermission role = new RolePermission();
		role.setRoleName("Viewer");

		UserAccount userAccount = new UserAccount();
		userAccount.setUserId(UUID.randomUUID());
		userAccount.setEmail(signUp.getEmail());
		userAccount.setPassword(signUp.getPassword());
		userAccount.setFirstName(signUp.getFirstName());
		userAccount.setLastName(signUp.getLastName());
		userAccount.setStatus(unverifiedStatus);
		userAccount.setRole(role);
		userAccount.setDepartment("");

		when(statusRepository.findByName("UNVERIFIED")).thenReturn(unverifiedStatus);
		when(rolePermissionRepository.findByRoleName("Viewer")).thenReturn(Optional.of(role));
		when(repository.save(any(UserAccount.class))).thenReturn(userAccount);

		when(oneTimePasswordService.createOneTimePassword(any(UUID.class), anyString())).thenReturn(true);

		Map<String, Object> result = (Map<String, Object>) accountService.createAccount(signUp);

		assertEquals("Account created successfully. OTP sent to your email.", result.get("message"));
	}

	@Test
	void testVerifyOtp_Success() {
		when(oneTimePasswordService.verifyOtp(anyString())).thenReturn("OTP verified successfully!");

		String result = accountService.verifyOtp(otpRequest);

		assertEquals("OTP verified successfully!", result);
	}

	@Test
	void testVerifyOtp_Failure() {
		when(oneTimePasswordService.verifyOtp(anyString())).thenReturn("OTP verification failed.");

		String result = accountService.verifyOtp(otpRequest);

		assertEquals("OTP verification failed.", result);
	}

	@Test
	void testRegisterOrganizationDetails_Success() {
		UUID userId = UUID.randomUUID();

		Status unverifiedStatus = new Status();
		unverifiedStatus.setName("UNVERIFIED");

		RolePermission role = new RolePermission();
		role.setRoleName("Viewer");

		UserAccount userAccount = new UserAccount();
		userAccount.setUserId(userId);
		userAccount.setEmail("testuser@example.com");
		userAccount.setPassword("password123");
		userAccount.setFirstName("John");
		userAccount.setLastName("Doe");
		userAccount.setStatus(unverifiedStatus);
		userAccount.setRole(role);
		userAccount.setDepartment("Engineering");

		OrganizationDetails savedOrgDetails = new OrganizationDetails();
		savedOrgDetails.setId(1L);
		when(repository.findByUserId(userId)).thenReturn(Optional.of(userAccount));
		when(detailsRepository.save(any(OrganizationDetails.class))).thenReturn(savedOrgDetails);
		when(repository.save(userAccount)).thenReturn(userAccount);

		Object result = accountService.registerOrganizationDetails(userId, orgDetailsDTO);

		assertNotNull(result);
		Map<String, Object> responseMap = (Map<String, Object>) result;
		assertEquals("Organization details registered successfully.", responseMap.get("message"));
		assertTrue(responseMap.containsKey("accessToken"));
	}

	@Test
	void testRegisterBillingDetails_Success() {
		Long orgId = 1L;
		OrganizationDetails orgDetails = new OrganizationDetails();

		when(detailsRepository.findById(orgId)).thenReturn(Optional.of(orgDetails));
		when(detailsRepository.save(any(OrganizationDetails.class))).thenReturn(orgDetails);

		String result = accountService.registerBillingDetails(orgId, new BillingInfoDTO());

		assertEquals("Billing Details registered successfully!", result);
	}

	@Test
	void testLoginUser_Success() {
		// Prepare mock data
		UserAccount user = new UserAccount();
		user.setEmail("testuser@example.com");
		user.setPassword("Password123");
		user.setUserId(UUID.randomUUID());  // Assume this is set for testing

		// Mock repository behavior
		when(repository.findByEmailAndPassword("testuser@example.com", "Password123")).thenReturn(user);

		// Mock JwtUtil behavior to return a fake token
		String fakeToken = "fake-jwt-token";
		try (MockedStatic<JwtUtil> mockedJwtUtil = mockStatic(JwtUtil.class)) {
			mockedJwtUtil.when(() -> JwtUtil.generateJwtToken("testuser@example.com", Map.of("userId", user.getUserId().toString(), "orgId", " ")))
					.thenReturn(fakeToken);

			// Call the method
			Map<String, Object> result = (Map<String, Object>) accountService.loginUser(new Login("testuser@example.com", "Password123"));

			// Assertions
			assertEquals("User logged in successfully.", result.get("message"));
			assertEquals(fakeToken, result.get("accessToken"));
		}
	}

	@Test
	void testLoginUser_Failure() {
		// Mock repository behavior for a failed login
		when(repository.findByEmailAndPassword("invalid@example.com", "WrongPassword")).thenReturn(null);

		// Call the method and assert the exception is thrown
		NotFoundException exception = assertThrows(NotFoundException.class, () -> {
			accountService.loginUser(new Login("invalid@example.com", "WrongPassword"));
		});

		assertEquals("Error: User not registered.", exception.getMessage());
	}


	@Test
	void testIsUserExists_True() {
		when(repository.existsByEmail("testuser@example.com")).thenReturn(true);

		boolean result = accountService.isUserExists("testuser@example.com");

		assertTrue(result);
	}

	@Test
	void testIsUserExists_False() {
		when(repository.existsByEmail("nonexistent@example.com")).thenReturn(false);

		boolean result = accountService.isUserExists("nonexistent@example.com");

		assertFalse(result);
	}

}
