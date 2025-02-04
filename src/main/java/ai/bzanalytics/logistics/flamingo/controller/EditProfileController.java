package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.UserDetails;
import ai.bzanalytics.logistics.flamingo.service.EditProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class EditProfileController {

	@Autowired
	private EditProfileService editProfileService;

	// Endpoint to update user profile
	@PutMapping("/update-profile/{email}")
	public String updateProfile(@PathVariable String email, @RequestParam String password,
			@RequestBody UserDetails userDetails) {
		try {
			// Call the service method to update the profile
			boolean isUpdated = editProfileService.updateProfile(email, password, userDetails);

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

}
