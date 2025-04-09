package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.*;
import ai.bzanalytics.logistics.flamingo.service.AccountService;
import ai.bzanalytics.logistics.flamingo.utils.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.UUID;

@Log4j2
@RestController
@RequestMapping("/api/V1/account")
@Tag(name = "User-v1", description = "User Operations")
@RequiredArgsConstructor
@CrossOrigin
public class UserController {

	private final AccountService accountService;

	@PostMapping("/create")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(
			summary = "Create User through Email",
			description = "Create a new user through email."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "User created successfully",
			content = @Content(schema = @Schema(implementation = SignUp.class))
	)

	public Object createAccount(@RequestBody SignUp signUp) {
		try {
			if (signUp.getPassword().equals(signUp.getConfirmPassword())) {
				return accountService.createAccount(signUp);
			} else {
				return "Password doesn't match";
			}
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error creating account: " + e.getMessage());
		}
	}

	@PostMapping("/verify-otp")
	@Operation(
			summary = "Verify OTP",
			description = "Verify the OTP sent to the user."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "OTP verified successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)

	public String verifyOtp(@RequestBody OtpRequest otpRequest) {
		try {
			return accountService.verifyOtp(otpRequest);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error verifying OTP: " + e.getMessage());
		}
	}

	@PostMapping("/register-organization-details")
	@Operation(
			summary = "Register Organization Details",
			description = "Register the details of the organization associated with the user."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Organization details registered successfully",
			content = @Content(schema = @Schema(implementation = OrganizationDetailsDTO.class))
	)

	public Object registerOrganizationDetails(@RequestHeader("Authorization") String authorizationHeader,
											  @RequestBody OrganizationDetailsDTO orgDetailsDTO) {
		try {
			String token = authorizationHeader.replace("Bearer ", "");
			Map<String, String> claims = JwtUtil.extractClaims(token);
			UUID userId = UUID.fromString(claims.get("userId"));
			return accountService.registerOrganizationDetails(userId, orgDetailsDTO);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Invalid organization details: " + e.getMessage());
		}
	}

	@PostMapping("/register-billing-details")
	@Operation(
			summary = "Register Billing Details",
			description = "Register billing information for the organization."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Billing details registered successfully",
			content = @Content(schema = @Schema(implementation = BillingInfoDTO.class))
	)

	public String registerBillingDetails(@RequestHeader("Authorization") String authorizationHeader,
										 @RequestBody BillingInfoDTO billingInfoDTO) {
		try {
			String token = authorizationHeader.replace("Bearer ", "");
			Map<String, String> claims = JwtUtil.extractClaims(token);
			if (!claims.containsKey("orgId")) {
				throw new RuntimeException("orgId is missing in the token.");
			}
			Long orgId = Long.parseLong(claims.get("orgId"));
			return accountService.registerBillingDetails(orgId, billingInfoDTO);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid billing details: " + e.getMessage());
		}
	}

	@PostMapping("/login")
	@Operation(
			summary = "Login User",
			description = "Log in a user with email and password."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Login successful",
			content = @Content(schema = @Schema(implementation = String.class))
	)


	public Object loginUser(@RequestBody Login login) {
		try {
			return accountService.loginUser(login);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error logging in user: " + e.getMessage());
		}
	}

	@GetMapping("/exists/{email}")
	@Operation(
			summary = "Check if User Exists",
			description = "Check if a user exists by their email address."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "User existence check successful",
			content = @Content(schema = @Schema(implementation = Boolean.class))
	)

	public boolean isUserExists(@PathVariable String email) {
		try {
			return accountService.isUserExists(email);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error checking user existence: " + e.getMessage());
		}
	}
}
