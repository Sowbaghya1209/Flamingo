package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.BillingInfoDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.BillingAddressInfo;
import ai.bzanalytics.logistics.flamingo.model.BillingInfo;
import ai.bzanalytics.logistics.flamingo.model.OrganizationDetails;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.repo.OrganizationDetailsRepository;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EditBillingServiceImpl implements EditBillingService {

	private final OrganizationDetailsRepository detailsRepository;

	public String updateBillingInfo(Long orgId, BillingInfoDTO billingInfoDTO) {

		Optional<OrganizationDetails> optionalUser = detailsRepository.findById(orgId);
		OrganizationDetails organizationDetails = optionalUser
			.orElseThrow(() -> new RuntimeException("User not found"));

		if (organizationDetails != null) {

			BillingInfo billingInfo = organizationDetails.getBillingInfo();
			if (billingInfo != null) {


				billingInfo.setCardNumber(billingInfoDTO.getCardNo());
				billingInfo.setCardExpiryMonth(billingInfoDTO.getExpirationMonth());
				billingInfo.setCardExpiryYear(billingInfoDTO.getExpirationYear());
				billingInfo.setCardCVV(billingInfoDTO.getSecurityCode());
				billingInfo.setCardHolderName(billingInfoDTO.getCardHolderName());
				// organizationDetails.setBillingInfo(billingInfo);
			}

			BillingAddressInfo billingAddressInfo = organizationDetails.getBillingAddressInfo();
			if (billingAddressInfo != null) {

				billingAddressInfo.setCountry(billingInfoDTO.getNewBillingCountry());
				billingAddressInfo.setAddressLine1(billingInfoDTO.getNewBillingAddressLine1());
				billingAddressInfo.setAddressLine2(billingInfoDTO.getNewBillingAddressLine2());
				billingAddressInfo.setCity(billingInfoDTO.getNewBillingCity());
				billingAddressInfo.setState(billingInfoDTO.getNewBillingState());
				billingAddressInfo.setPostalCode(billingInfoDTO.getNewBillingPostalCode());

			}
			detailsRepository.save(organizationDetails);

			return "Billing information updated successfully!";
		}

		throw new NotFoundException("User not found!");
	}

	public BillingInfoDTO getBillingInfo(Long orgId) {

		Optional<OrganizationDetails> optionalUser = detailsRepository.findById(orgId);
		OrganizationDetails organizationDetails = optionalUser
			.orElseThrow(() -> new NotFoundException("User not found"));

		BillingInfo billingInfo = organizationDetails.getBillingInfo();
		BillingAddressInfo billingAddressInfo = organizationDetails.getBillingAddressInfo();

		BillingInfoDTO billingInfoDTO = new BillingInfoDTO();

		if (billingInfo != null) {
			billingInfoDTO.setCardNo(billingInfo.getCardNumber());
			billingInfoDTO.setExpirationMonth(billingInfo.getCardExpiryMonth());
			billingInfoDTO.setExpirationYear(billingInfo.getCardExpiryYear());
			billingInfoDTO.setSecurityCode(billingInfo.getCardCVV());
			billingInfoDTO.setCardHolderName(billingInfo.getCardHolderName());
		}

		if (billingAddressInfo != null) {
			billingInfoDTO.setNewBillingCountry(billingAddressInfo.getCountry());
			billingInfoDTO.setNewBillingAddressLine1(billingAddressInfo.getAddressLine1());
			billingInfoDTO.setNewBillingAddressLine2(billingAddressInfo.getAddressLine2());
			billingInfoDTO.setNewBillingCity(billingAddressInfo.getCity());
			billingInfoDTO.setNewBillingState(billingAddressInfo.getState());
			billingInfoDTO.setNewBillingPostalCode(billingAddressInfo.getPostalCode());
		}

		return billingInfoDTO;
	}

}
