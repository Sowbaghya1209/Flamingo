package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.*;
import ai.bzanalytics.logistics.flamingo.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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

	// Endpoint to verify OTP
	@PostMapping("/verify-otp")
	public String verifyOtp(@RequestBody OtpRequest otpRequest) {
		return accountService.verifyOtp(otpRequest);
	}

	// Endpoint to register user (After OTP verification)
	@PostMapping("/register-User-details")
	public String registerUser(@RequestParam String email, @RequestBody UserDetails userDetails) {
		try {
			return accountService.registerUserDetails(email, userDetails);
		}
		catch (Exception e) {
			return "Error registering User details: " + e.getMessage();
		}
	}

	@PostMapping("/register-organization-details")
	public String registerOrganizationDetails(@RequestParam String email,
			@RequestBody OrganizationDetailsDTO orgDetailsDTO) {
		try {
			return accountService.registerOrganizationDetails(email, orgDetailsDTO);
		}
		catch (Exception e) {
			return "Error registering organization details: " + e.getMessage();
		}
	}

	@PostMapping("/register-billing-details")
	public String registerBillingDetails(@RequestParam String email, @RequestBody BillingInfoDTO billingInfoDTO) {
		try {
			return accountService.registerBillingDetails(email, billingInfoDTO);
		}
		catch (Exception e) {
			return "Error registering billing details: " + e.getMessage();
		}
	}

	// Endpoint to login user
	@PostMapping("/login")
	public String loginUser(@RequestBody Login login) {
		return accountService.loginUser(login);
	}

	// Endpoint to check if user exists
	@GetMapping("/exists/{email}")
	public boolean isUserExists(@PathVariable String email) {
		return accountService.isUserExists(email);
	}

}