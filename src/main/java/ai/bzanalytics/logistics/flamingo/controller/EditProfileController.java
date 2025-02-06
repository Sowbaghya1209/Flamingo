package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.OrganizationDetailsDTO;
import ai.bzanalytics.logistics.flamingo.dto.SignUp;
import ai.bzanalytics.logistics.flamingo.dto.UserDetails;
import ai.bzanalytics.logistics.flamingo.service.EditProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class EditProfileController {

	@Autowired
	private EditProfileService editProfileService;

	@PutMapping("/update-profile/{email}")
	public String updateProfile(@PathVariable String email, @RequestBody UserDetails userDetails) {
		try {
			// Call the service method to update the profile
			boolean isUpdated = editProfileService.updateProfile(email, userDetails);

			if (isUpdated) {
				return "Profile updated successfully!";
			}
			else {
				return "User not found or update failed!";
			}
		}
		catch (Exception e) {
			return "Error updating profile: " + e.getMessage();
		}
	}

	@PutMapping("/update-user/{email}")
	public String updateUserAccount(@PathVariable String email, @RequestBody SignUp editDetails) {
		try {
			// Call the service method to update the profile
			boolean isUpdated = editProfileService.updateUserAccount(email, editDetails);

			if (isUpdated) {
				return "Account updated successfully!";
			}
			else {
				return "User not found or update failed!";
			}
		}
		catch (Exception e) {
			return "Error updating profile: " + e.getMessage();
		}
	}

	@GetMapping("/userAccount/{email}")
	public SignUp getUserAccountDetails(@PathVariable String email) {
		return editProfileService.getUserProfile(email);
	}

	@GetMapping("/userDetails/{email}")
	public UserDetails getUserDetails(@PathVariable String email) {
		return editProfileService.getUserDetails(email);
	}

}
