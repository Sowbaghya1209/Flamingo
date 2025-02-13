package ai.bzanalytics.logistics.flamingo.controller;


import ai.bzanalytics.logistics.flamingo.dto.SignUp;
import ai.bzanalytics.logistics.flamingo.dto.UserDetails;
import ai.bzanalytics.logistics.flamingo.service.EditProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class EditProfileController {


    private EditProfileService editProfileService;


    @PutMapping("/update-profile/{email}")
    public String updateProfile(@PathVariable String email, @RequestBody SignUp userDetails) {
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
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error updating profile: " + e.getMessage());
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
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error updating account: " + e.getMessage());
        }
    }


    @GetMapping("/userAccount/{email}")


    public SignUp getUserAccountDetails(@PathVariable String email) {
        try {
            return editProfileService.getUserProfile(email);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error fetching user account details: " + e.getMessage());
        }
    }


    @GetMapping("/userDetails/{email}")
    public UserDetails getUserDetails(@PathVariable String email) {
        try {
            return editProfileService.getUserDetails(email);
        }
        catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error fetching user details: " + e.getMessage());
        }
    }


}
