package ai.bzanalytics.logistics.flamingo.service;


import ai.bzanalytics.logistics.flamingo.dto.SignUp;
import ai.bzanalytics.logistics.flamingo.dto.UserDetails;


public interface EditProfileService {


	public boolean updateProfile(String email, SignUp editDetails);


	public boolean updateUserAccount(String email, SignUp editDetails);


	public SignUp getUserProfile(String email);


	public UserDetails getUserDetails(String email);


}
