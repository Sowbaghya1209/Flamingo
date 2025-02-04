package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.OrganizationDetailsDTO;
import ai.bzanalytics.logistics.flamingo.service.EditOrganizationDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class EditOrganizationDetailsController {

	@Autowired
	private EditOrganizationDetailService editOrganizationDetailService;

	// Endpoint to update organization details
	@PutMapping("/update-organization-details/{email}")
	public String updateOrganizationDetails(@PathVariable String email,
			@RequestBody OrganizationDetailsDTO organizationDetailsDTO) {
		try {
			// Call the service to update organization details
			boolean isUpdated = editOrganizationDetailService.updateOrganization(email, organizationDetailsDTO);

			if (isUpdated) {
				return "Organization details updated successfully!";
			}
			else {
				return "User not found or update failed!";
			}
		}
		catch (Exception e) {
			return "Error updating organization details: " + e.getMessage();
		}
	}

	@GetMapping("/orgDetails/{email}")
	public OrganizationDetailsDTO getOrganizationDetails(@PathVariable String email) {
		return editOrganizationDetailService.getOrganizationDetails(email);
	}

}
