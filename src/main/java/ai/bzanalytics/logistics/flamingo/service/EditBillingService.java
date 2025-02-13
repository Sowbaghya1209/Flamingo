package ai.bzanalytics.logistics.flamingo.service;


import ai.bzanalytics.logistics.flamingo.dto.BillingInfoDTO;


public interface EditBillingService {


	public String updateBillingInfo(Long orgId, BillingInfoDTO billingInfoDTO);


	public BillingInfoDTO getBillingInfo(Long orgId);


}
