package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.UserDetails;

public interface EditProfileService {

	public boolean updateProfile(String email, String password, UserDetails editDetails);

}
