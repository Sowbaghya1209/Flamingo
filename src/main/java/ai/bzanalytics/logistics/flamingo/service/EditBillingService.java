package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.BillingInfoDTO;

public interface EditBillingService {

	public String updateBillingInfo(String email, BillingInfoDTO billingInfoDTO);

	public BillingInfoDTO getBillingInfo(String email);

}
