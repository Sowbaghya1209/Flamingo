package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.UserDetails;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.model.UserInfo;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EditProfileImpl implements EditProfileService {

	@Autowired
	private UserRepository repository;

	@Override
	public boolean updateProfile(String email, String password, UserDetails editDetails) {
		// Find the user account by email
		Optional<UserAccount> optionalUser = repository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));

		// If the user exists, proceed to update the profile info
		if (userAccount != null) {
			userAccount.setPassword(password);
			UserInfo userInfo = userAccount.getUserInfo(); // Assuming UserAccount has a
			// UserInfo relationship

			// Update fields only if they're not null (or check any custom validation)
			if (editDetails.getFirstName() != null) {
				userInfo.setFirstName(editDetails.getFirstName());
			}
			if (editDetails.getLastName() != null) {
				userInfo.setFirstName(editDetails.getLastName());
			}

			// Save the updated UserInfo object
			repository.save(userAccount); // Ensure that the `userAccount` and `userInfo`
			// are properly linked in the repository

			return true;
		}

		return false; // Return false if the user with the given email doesn't exist
	}

}
