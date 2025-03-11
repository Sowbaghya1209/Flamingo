package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.SignUp;
import ai.bzanalytics.logistics.flamingo.dto.UserDetails;
import ai.bzanalytics.logistics.flamingo.service.EditProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Tag(name = "User Profile-v1", description = "User Profile Operations")
@RestController
@RequestMapping("/api/V1/user")
@RequiredArgsConstructor
public class EditProfileController {

	private final EditProfileService editProfileService;

	@PutMapping("/update-profile/{email}")
	@Operation(
			summary = "Update User Profile",
			description = "Update the profile details of the user."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Profile updated successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)

	public String updateProfile(@PathVariable String email, @RequestBody SignUp userDetails) {
		try {

			boolean isUpdated = editProfileService.updateProfile(email, userDetails);

			if (isUpdated) {
				return "Profile updated successfully!";
			} else {
				return "User not found or update failed!";
			}
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error updating profile: " + e.getMessage());
		}
	}

	@PutMapping("/update-user/{email}")
	@Operation(
			summary = "Update User Account",
			description = "Update the user account details."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Account updated successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)

	public String updateUserAccount(@PathVariable String email, @RequestBody SignUp editDetails) {
		try {

			boolean isUpdated = editProfileService.updateUserAccount(email, editDetails);

			if (isUpdated) {
				return "Account updated successfully!";
			} else {
				return "User not found or update failed!";
			}
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error updating account: " + e.getMessage());
		}
	}

	@GetMapping("/userAccount/{email}")
	@Operation(
			summary = "Get User Account Details",
			description = "Retrieve the account details of the user by email."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "User account details retrieved successfully",
			content = @Content(schema = @Schema(implementation = SignUp.class))
	)

	public SignUp getUserAccountDetails(@PathVariable String email) {
		try {
			return editProfileService.getUserProfile(email);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error fetching user account details: " + e.getMessage());
		}
	}

	@GetMapping("/userDetails/{email}")
	@Operation(
			summary = "Get User Details",
			description = "Retrieve the user details of the user by email."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "User details retrieved successfully",
			content = @Content(schema = @Schema(implementation = UserDetails.class))
	)

	public UserDetails getUserDetails(@PathVariable String email) {
		try {
			return editProfileService.getUserDetails(email);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error fetching user details: " + e.getMessage());
		}
	}
}
