package ai.bzanalytics.logistics.flamingo.service;


import ai.bzanalytics.logistics.flamingo.dto.OrganizationDetailsDTO;


public interface EditOrganizationDetailService {


	public boolean updateOrganization(String email, OrganizationDetailsDTO editDetails);


	public OrganizationDetailsDTO getOrganizationDetails(String email);


}
