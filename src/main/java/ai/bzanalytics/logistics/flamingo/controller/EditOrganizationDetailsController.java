package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.OrganizationDetailsDTO;
import ai.bzanalytics.logistics.flamingo.service.EditOrganizationDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Tag(name = "Organization Details-v1", description = "Operations related to Organization Details")
@RestController
@RequestMapping("/api/V1/user")
@RequiredArgsConstructor
@CrossOrigin
public class EditOrganizationDetailsController {

	private final EditOrganizationDetailService editOrganizationDetailService;

	@PutMapping("/update-organization-details/{email}")
	@Operation(
			summary = "Update Organization Details",
			description = "Update the organization details for the user by email."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Organization details updated successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)

	public String updateOrganizationDetails(@PathVariable String email,
											@RequestBody OrganizationDetailsDTO organizationDetailsDTO) {
		try {
			boolean isUpdated = editOrganizationDetailService.updateOrganization(email, organizationDetailsDTO);

			if (isUpdated) {
				return "Organization details updated successfully!";
			} else {
				return "User not found or update failed!";
			}
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error updating organization details: " + e.getMessage());
		}
	}

	@GetMapping("/orgDetails/{email}")
	@Operation(
			summary = "Get Organization Details",
			description = "Retrieve the organization details for the user by email."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Organization details retrieved successfully",
			content = @Content(schema = @Schema(implementation = OrganizationDetailsDTO.class))
	)

	public OrganizationDetailsDTO getOrganizationDetails(@PathVariable String email) {
		try {
			return editOrganizationDetailService.getOrganizationDetails(email);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error fetching organization details: " + e.getMessage());
		}
	}
}
