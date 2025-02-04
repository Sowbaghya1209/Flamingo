package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.model.OneTimePassword;

import java.util.UUID;

public interface OneTimePasswordService {

	boolean createOneTimePassword(UUID id, String oneTimePassword);

	public String verifyOtp(String otp);

}
