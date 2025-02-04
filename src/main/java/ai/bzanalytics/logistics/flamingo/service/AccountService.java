package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.*;

public interface AccountService {

	public Object createAccount(SignUp signUp);

	public String verifyOtp(OtpRequest otpRequest);

	public String registerUserDetails(String email, UserDetails userDetails);

	public String loginUser(Login login);

	public boolean isUserExists(String email);

	public String registerOrganizationDetails(String email, OrganizationDetailsDTO orgDetailsDTO);

	public String registerBillingDetails(String email, BillingInfoDTO billingInfoDTO);

}
