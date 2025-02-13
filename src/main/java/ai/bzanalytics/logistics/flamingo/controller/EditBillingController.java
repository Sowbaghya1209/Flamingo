
package ai.bzanalytics.logistics.flamingo.controller;


import ai.bzanalytics.logistics.flamingo.dto.BillingInfoDTO;
import ai.bzanalytics.logistics.flamingo.service.EditBillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class EditBillingController {
    final private EditBillingService editBillingService;
    @PutMapping("/update-billing-info/{orgId}")
    public String updateBillingInfo(@PathVariable Long orgId, @RequestBody BillingInfoDTO billingInfoDTO) {
        try {
            return editBillingService.updateBillingInfo(orgId, billingInfoDTO);
        }
        catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error updating billing information: " + e.getMessage());
        }
    }


    @GetMapping("/billingInfo/{orgId}")
    public BillingInfoDTO getBillingInfo(@PathVariable  Long orgId) {
        try {
            return editBillingService.getBillingInfo(orgId);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Billing information not found: " + e.getMessage());
        }
    }
}





