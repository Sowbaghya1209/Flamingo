package ai.bzanalytics.logistics.flamingo.service;


import ai.bzanalytics.logistics.flamingo.dto.*;


import java.util.UUID;


public interface AccountService {


	public Object createAccount(SignUp signUp);


	public String verifyOtp(OtpRequest otpRequest);


	public String loginUser(Login login);


	public boolean isUserExists(String email);


	public Object registerOrganizationDetails(UUID userId, OrganizationDetailsDTO orgDetailsDTO);


	public String registerBillingDetails(Long orgId,BillingInfoDTO billingInfoDTO);


}
