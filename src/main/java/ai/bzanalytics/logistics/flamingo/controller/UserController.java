package ai.bzanalytics.logistics.flamingo.controller;


import ai.bzanalytics.logistics.flamingo.dto.*;
import ai.bzanalytics.logistics.flamingo.service.AccountService;
import ai.bzanalytics.logistics.flamingo.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


import java.util.Map;
import java.util.UUID;


@RestController
@RequestMapping("/api/account")
@RequiredArgsConstructor
public class UserController {


	final private AccountService accountService;


	@PostMapping("/create")
	public Object createAccount(@RequestBody SignUp signUp) {
		try {


			if (signUp.getPassword().equals(signUp.getConfirmPassword())) {
				return accountService.createAccount(signUp);
			}
			else {
				return "Password doesn't match";
			}
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error creating account: " + e.getMessage());
		}
	}


	@PostMapping("/verify-otp")
	public String verifyOtp(@RequestBody OtpRequest otpRequest) {
		try {
			return accountService.verifyOtp(otpRequest);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error verifying otp: " + e.getMessage());
		}
	}






	@PostMapping("/register-organization-details")
	public Object registerOrganizationDetails(@RequestHeader("Authorization") String authorizationHeader,
											  @RequestBody OrganizationDetailsDTO orgDetailsDTO) {
		try {
			String token = authorizationHeader.replace("Bearer ", "");
			Map<String, String> claims = JwtUtil.extractClaims(token);
			System.out.println("claims : "+claims);
			UUID userId = UUID.fromString(claims.get("userId"));
			System.out.println("userId : "+userId);
			return accountService.registerOrganizationDetails(userId, orgDetailsDTO);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Invalid organization details: " + e.getMessage());
		}
	}


	@PostMapping("/register-billing-details")
	public String registerBillingDetails(@RequestHeader("Authorization") String authorizationHeader, @RequestBody BillingInfoDTO billingInfoDTO) {
		try {
			String token = authorizationHeader.replace("Bearer ", "");
			Map<String, String> claims = JwtUtil.extractClaims(token);
			if (!claims.containsKey("orgId")) {
				throw new RuntimeException("orgId is missing in the token.");
			}
			String orgIdStr = claims.get("orgId");
			Long orgId = Long.parseLong(orgIdStr);
			return accountService.registerBillingDetails(orgId, billingInfoDTO);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid billing details: " + e.getMessage());
		}
	}




	@PostMapping("/login")
	public String loginUser(@RequestBody Login login) {
		try {
			return accountService.loginUser(login);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error logging in user: " + e.getMessage());
		}
	}




	@GetMapping("/exists/{email}")
	public boolean isUserExists(@PathVariable String email) {
		try {
			return accountService.isUserExists(email);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error checking user existence: " + e.getMessage());
		}
	}


}

