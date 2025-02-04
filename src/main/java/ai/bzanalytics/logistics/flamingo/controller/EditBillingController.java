package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.BillingInfoDTO;
import ai.bzanalytics.logistics.flamingo.service.EditBillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class EditBillingController {

	@Autowired
	private EditBillingService editBillingService;

	// Endpoint to update billing information
	@PutMapping("/update-billing-info/{email}")
	public String updateBillingInfo(@PathVariable String email, @RequestBody BillingInfoDTO billingInfoDTO) {
		try {
			// Call the service to update billing information
			return editBillingService.updateBillingInfo(email, billingInfoDTO);
		}
		catch (Exception e) {
			return "Error updating billing information: " + e.getMessage();
		}
	}

	@GetMapping("/billingInfo/{email}")
	public BillingInfoDTO getBillingInfo(@PathVariable String email) {
		return editBillingService.getBillingInfo(email);
	}

}
