package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.*;
import ai.bzanalytics.logistics.flamingo.service.AccountService;
import ai.bzanalytics.logistics.flamingo.utils.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

	private MockMvc mockMvc;

	@Mock
	private AccountService accountService;

	@InjectMocks
	private UserController userController;

	private ObjectMapper objectMapper;

	@BeforeEach
	public void setup() {
		mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
		objectMapper = new ObjectMapper();
	}

	@Test
	void testCreateAccount() throws Exception {
		SignUp signUp = new SignUp();
		signUp.setPassword("password");
		signUp.setConfirmPassword("password");

		when(accountService.createAccount(any(SignUp.class))).thenReturn("Account created successfully!");

		mockMvc
			.perform(post("/api/account/create").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(signUp)))
			.andExpect(status().isOk())
			.andExpect(content().string("Account created successfully!"));
	}

	@Test
	void testCreateAccountPasswordMismatch() throws Exception {
		SignUp signUp = new SignUp();
		signUp.setPassword("password");
		signUp.setConfirmPassword("wrongpassword");

		mockMvc
			.perform(post("/api/account/create").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(signUp)))
			.andExpect(status().isOk())
			.andExpect(content().string("Password doesn't match"));
	}

	@Test
	void testVerifyOtp() throws Exception {
		OtpRequest otpRequest = new OtpRequest();
		otpRequest.setOtp("123456");

		when(accountService.verifyOtp(any(OtpRequest.class))).thenReturn("OTP verified successfully!");

		mockMvc
			.perform(post("/api/account/verify-otp").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(otpRequest)))
			.andExpect(status().isOk())
			.andExpect(content().string("OTP verified successfully!"));
	}

	@Test
	void testLoginUser() throws Exception {
		Login login = new Login();
		login.setEmail("user@example.com");
		login.setPassword("password");

		when(accountService.loginUser(any(Login.class))).thenReturn("Login successful!");

		mockMvc
			.perform(post("/api/account/login").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(login)))
			.andExpect(status().isOk())
			.andExpect(content().string("Login successful!"));
	}

	@Test
	void testIsUserExists() throws Exception {
		String email = "user@example.com";
		boolean exists = true;

		when(accountService.isUserExists(email)).thenReturn(exists);

		mockMvc.perform(get("/api/account/exists/{email}", email))
			.andExpect(status().isOk())
			.andExpect(content().string("true"));
		verify(accountService, times(1)).isUserExists(email);
	}

	@Test
	void testCreateAccountException() throws Exception {
		SignUp signUp = new SignUp();
		signUp.setPassword("password");
		signUp.setConfirmPassword("password");

		when(accountService.createAccount(any(SignUp.class)))
			.thenThrow(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error creating account"));

		mockMvc
			.perform(post("/api/account/create").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(signUp)))
			.andExpect(status().isBadRequest());
	}

	@Test
	void testRegisterBillingDetails_Success() {
		// Mock Authorization Header
		String token = "mockedJwtToken";
		String authorizationHeader = "Bearer " + token;

		// Mock Claims
		Map<String, String> claims = Map.of("orgId", "123");

		// Mock Static Method
		try (var mockedJwtUtil = Mockito.mockStatic(JwtUtil.class)) {
			mockedJwtUtil.when(() -> JwtUtil.extractClaims(token)).thenReturn(claims);

			// Mock Service Call
			when(accountService.registerBillingDetails(any(Long.class), any(BillingInfoDTO.class)))
				.thenReturn("Billing Details registered successfully!");

			// Call the Controller Method
			BillingInfoDTO billingInfoDTO = new BillingInfoDTO();
			String response = userController.registerBillingDetails(authorizationHeader, billingInfoDTO);

			// Assertions
			Assertions.assertEquals("Billing Details registered successfully!", response);
			verify(accountService, times(1)).registerBillingDetails(123L, billingInfoDTO);
		}
	}

	@Test
	void testRegisterBillingDetails() throws Exception {
		// Mock JWT claims
		Map<String, String> claims = new HashMap<>();
		claims.put("orgId", "123");

		// Mock BillingInfoDTO payload
		BillingInfoDTO billingInfoDTO = new BillingInfoDTO();
		billingInfoDTO.setCardNo("4111111111111111");
		billingInfoDTO.setExpirationMonth("12");
		billingInfoDTO.setExpirationYear("2026");

		// Mock JWT Util to return the claims
		try (MockedStatic<JwtUtil> mockedJwtUtil = Mockito.mockStatic(JwtUtil.class)) {
			mockedJwtUtil.when(() -> JwtUtil.extractClaims("mocked-token")).thenReturn(claims);
			Long orgId = Long.parseLong(claims.get("orgId"));

			// Mock service layer response
			when(accountService.registerBillingDetails(eq(orgId), any(BillingInfoDTO.class)))
				.thenReturn("Billing Details registered successfully!");

			// Perform the request using MockMvc
			mockMvc
				.perform(post("/api/account/register-billing-details")
					.header(HttpHeaders.AUTHORIZATION, "Bearer mocked-token")
					.contentType(MediaType.APPLICATION_JSON)
					.content(objectMapper.writeValueAsString(billingInfoDTO)))
				.andExpect(status().isOk()) // Expect 200 OK
				.andExpect(content().string("Billing Details registered successfully!"));
		}
	}

	void testRegisterOrganizationDetails() throws Exception {

		OrganizationDetailsDTO orgDetailsDTO = new OrganizationDetailsDTO();
		orgDetailsDTO.setGSTIN("1234567890");
		orgDetailsDTO.setCompanyName("Test Company");
		orgDetailsDTO.setCompanyEmail("test@company.com");
		orgDetailsDTO.setCompanyPhNo("1234567890");
		orgDetailsDTO.setCountry("India");
		orgDetailsDTO.setAddressLine1("Street 1");
		orgDetailsDTO.setAddressLine2("Street 2");
		orgDetailsDTO.setCity("City");
		orgDetailsDTO.setState("State");
		orgDetailsDTO.setPostalCode("123456");

		String token = "Bearer dummyToken";
		Map<String, String> claims = new HashMap<>();
		claims.put("userId", "123e4567-e89b-12d3-a456-426614174000");

		try (MockedStatic<JwtUtil> mockedJwtUtil = Mockito.mockStatic(JwtUtil.class)) {
			mockedJwtUtil.when(() -> JwtUtil.extractClaims(token)).thenReturn(claims);

			UUID userId = UUID.fromString(claims.get("userId"));

			when(accountService.registerOrganizationDetails(eq(userId), any(OrganizationDetailsDTO.class)))
				.thenReturn(Map.of("message", "Organization details registered successfully.", "accessToken",
						"newAccessToken"));

			mockMvc
				.perform(post("/api/account/register-organization-details").header(HttpHeaders.AUTHORIZATION, token)
					.contentType(MediaType.APPLICATION_JSON)
					.content(objectMapper.writeValueAsString(orgDetailsDTO)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Organization details registered successfully."))
				.andExpect(jsonPath("$.accessToken").value("newAccessToken"));

			verify(accountService, times(1)).registerOrganizationDetails(any(UUID.class),
					any(OrganizationDetailsDTO.class));
		}
	}

}
