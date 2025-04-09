package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.BillingInfoDTO;
import ai.bzanalytics.logistics.flamingo.service.EditBillingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Tag(name = "Billing Info-v1", description = "Operations related to Billing Information")
@RestController
@RequestMapping("/api/V1/user")
@RequiredArgsConstructor
@CrossOrigin
public class EditBillingController {

	private final EditBillingService editBillingService;

	@PutMapping("/update-billing-info/{orgId}")
	@Operation(
			summary = "Update Billing Information",
			description = "Update the billing information for the organization."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Billing information updated successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)

	public String updateBillingInfo(@PathVariable Long orgId, @RequestBody BillingInfoDTO billingInfoDTO) {
		try {
			return editBillingService.updateBillingInfo(orgId, billingInfoDTO);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error updating billing information: " + e.getMessage());
		}
	}

	@GetMapping("/billingInfo/{orgId}")
	@Operation(
			summary = "Get Billing Information",
			description = "Retrieve the billing information for the organization."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Billing information retrieved successfully",
			content = @Content(schema = @Schema(implementation = BillingInfoDTO.class))
	)

	public BillingInfoDTO getBillingInfo(@PathVariable Long orgId) {
		try {
			return editBillingService.getBillingInfo(orgId);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,
					"Billing information not found: " + e.getMessage());
		}
	}
}
