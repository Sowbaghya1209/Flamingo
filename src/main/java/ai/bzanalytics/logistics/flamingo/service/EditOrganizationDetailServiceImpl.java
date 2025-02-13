package ai.bzanalytics.logistics.flamingo.service;


import ai.bzanalytics.logistics.flamingo.dto.OrganizationDetailsDTO;
import ai.bzanalytics.logistics.flamingo.dto.UserDetails;
import ai.bzanalytics.logistics.flamingo.model.OrganizationDetails;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.model.UserInfo;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.Optional;


@Service
@RequiredArgsConstructor
public class EditOrganizationDetailServiceImpl implements EditOrganizationDetailService {


	final private UserRepository repository;


	@Override
	public boolean updateOrganization(String email, OrganizationDetailsDTO editDetails) {
		// Find the user account by email
		Optional<UserAccount> optionalUser = repository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));


		// If the user exists, proceed to update the profile info
		if (userAccount != null) {
			OrganizationDetails organizationDetails = userAccount.getOrganizationDetails();
			if (editDetails.getCompanyName() != null) {
				organizationDetails.setCompanyName(editDetails.getCompanyName());
			}
			if (editDetails.getCompanyEmail() != null) {
				organizationDetails.setCompanyEmail(editDetails.getCompanyEmail());
			}


			if (editDetails.getGSTIN() != null) {
				organizationDetails.setGSTIN(editDetails.getGSTIN());
			}
			if (editDetails.getAddressLine1() != null) {
				organizationDetails.setAddressLine1(editDetails.getAddressLine1());
			}
			if (editDetails.getAddressLine2() != null) {
				organizationDetails.setAddressLine2(editDetails.getAddressLine2());
			}
			if (editDetails.getCity() != null) {
				organizationDetails.setCity(editDetails.getCity());
			}
			if (editDetails.getState() != null) {
				organizationDetails.setState(editDetails.getState());
			}
			if (editDetails.getPostalCode() != null) {
				organizationDetails.setPostalCode(editDetails.getPostalCode());
			}
			if (editDetails.getCompanyPhNo() != null) {
				organizationDetails.setCompanyPhNo(editDetails.getCompanyPhNo());
			}
			if (editDetails.getCountry() != null) {
				organizationDetails.setCountry(editDetails.getCountry());
			}


			if (editDetails.getCompanyPhNo() != null) {
				organizationDetails.setCompanyPhNo(editDetails.getCompanyPhNo());
			}


			// Save the updated UserInfo object
			repository.save(userAccount); // Ensure that the `userAccount` and `userInfo`
			// are properly linked in the repository


			return true;
		}


		return false; // Return false if the user with the given email doesn't exist
	}


	public OrganizationDetailsDTO getOrganizationDetails(String email) {
		// Find the user account by email
		Optional<UserAccount> optionalUser = repository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));


		OrganizationDetails organizationDetails = userAccount.getOrganizationDetails();


		if (organizationDetails == null) {
			throw new RuntimeException("Organization details not found for this user");
		}


		// Map entity to DTO (without builder)
		OrganizationDetailsDTO dto = new OrganizationDetailsDTO();
		dto.setCompanyName(organizationDetails.getCompanyName());
		dto.setCompanyEmail(organizationDetails.getCompanyEmail());
		dto.setGSTIN(organizationDetails.getGSTIN());
		dto.setAddressLine1(organizationDetails.getAddressLine1());
		dto.setAddressLine2(organizationDetails.getAddressLine2());
		dto.setCity(organizationDetails.getCity());
		dto.setState(organizationDetails.getState());
		dto.setPostalCode(organizationDetails.getPostalCode());
		dto.setCompanyPhNo(organizationDetails.getCompanyPhNo());
		dto.setCountry(organizationDetails.getCountry());


		return dto;
	}


}
