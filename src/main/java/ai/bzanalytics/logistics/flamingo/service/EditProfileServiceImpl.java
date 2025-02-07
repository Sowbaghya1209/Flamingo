package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.SignUp;
import ai.bzanalytics.logistics.flamingo.dto.UserDetails;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.model.UserInfo;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EditProfileServiceImpl implements EditProfileService {

	private UserRepository repository;

	@Override
	public boolean updateProfile(String email, UserDetails editDetails) {

		Optional<UserAccount> optionalUser = repository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
		if (userAccount != null) {
			if (email != null) {
				userAccount.setEmail(email);
			}
			UserInfo userInfo = userAccount.getUserInfo();
			if (editDetails.getFirstName() != null) {
				userInfo.setFirstName(editDetails.getFirstName());
			}
			if (editDetails.getLastName() != null) {
				userInfo.setFirstName(editDetails.getLastName());
			}

			if (editDetails.getDepartment() != null) {
				userInfo.setDepartment(editDetails.getDepartment());
			}
			if (editDetails.getRole() != null) {
				userInfo.setDepartment(editDetails.getRole());
			}
			repository.save(userAccount);
			return true;
		}

		return false;
	}

	public boolean updateUserAccount(String email, SignUp editDetails) {
		Optional<UserAccount> optionalUser = repository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
		if (userAccount != null) {
			userAccount.setPassword(editDetails.getPassword());
			repository.save(userAccount);
			return true;
		}
		return false;
	}

	public SignUp getUserProfile(String email) {
		Optional<UserAccount> optionalUser = repository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
		SignUp dto = new SignUp();
		dto.setUserId(userAccount.getUserId());
		dto.setEmail(userAccount.getEmail());
		dto.setPassword(userAccount.getPassword());
		return dto;
	}

	public UserDetails getUserDetails(String email) {
		Optional<UserAccount> optionalUser = repository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));
		UserDetails dto = new UserDetails();
		if (userAccount.getUserInfo() != null) {
			dto.setFirstName(userAccount.getUserInfo().getFirstName());
			dto.setLastName(userAccount.getUserInfo().getLastName());
			dto.setDepartment(userAccount.getUserInfo().getDepartment());
			dto.setRole(userAccount.getUserInfo().getRole().getRoleName());
		}
		return dto;
	}

}