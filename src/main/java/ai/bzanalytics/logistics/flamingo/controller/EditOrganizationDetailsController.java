package ai.bzanalytics.logistics.flamingo.controller;


import ai.bzanalytics.logistics.flamingo.dto.OrganizationDetailsDTO;
import ai.bzanalytics.logistics.flamingo.service.EditOrganizationDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class EditOrganizationDetailsController {


	final private EditOrganizationDetailService editOrganizationDetailService;
	@PutMapping("/update-organization-details/{email}")
	public String updateOrganizationDetails(@PathVariable String email,
											@RequestBody OrganizationDetailsDTO organizationDetailsDTO) {
		try {
			boolean isUpdated = editOrganizationDetailService.updateOrganization(email, organizationDetailsDTO);


			if (isUpdated) {
				return "Organization details updated successfully!";
			}
			else {
				return "User not found or update failed!";
			}
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error updating organization details: " + e.getMessage());
		}
	}


	@GetMapping("/orgDetails/{email}")
	public OrganizationDetailsDTO getOrganizationDetails(@PathVariable String email) {
		try {
			return editOrganizationDetailService.getOrganizationDetails(email);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error fetching organization details: " + e.getMessage());
		}
	}


}
