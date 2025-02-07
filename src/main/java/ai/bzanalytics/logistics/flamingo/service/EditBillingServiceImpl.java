package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.BillingInfoDTO;
import ai.bzanalytics.logistics.flamingo.model.BillingAddressInfo;
import ai.bzanalytics.logistics.flamingo.model.BillingInfo;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EditBillingServiceImpl implements EditBillingService {

	private UserRepository userRepository;

	public String updateBillingInfo(String email, BillingInfoDTO billingInfoDTO) {

		Optional<UserAccount> optionalUser = userRepository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));

		if (userAccount != null) {
			// Update BillingInfo if available
			BillingInfo billingInfo = userAccount.getBillingInfo();
			if (billingInfo != null) {

				// Update card details in BillingInfo
				billingInfo.setCardNumber(billingInfoDTO.getCardNo());
				billingInfo.setCardExpiryMonth(billingInfoDTO.getExpirationMonth());
				billingInfo.setCardExpiryYear(billingInfoDTO.getExpirationYear());
				billingInfo.setCardCVV(billingInfoDTO.getSecurityCode());
				billingInfo.setCardHolderName(billingInfoDTO.getCardHolderName());
				userAccount.setBillingInfo(billingInfo);
			}

			// Update BillingAddressInfo if the user provided a new address
			BillingAddressInfo billingAddressInfo = userAccount.getBillingAddressInfo();
			if (billingAddressInfo != null) {

				// If the user chose to provide a new address, update the address details
				billingAddressInfo.setCountry(billingInfoDTO.getNewBillingCountry());
				billingAddressInfo.setAddressLine1(billingInfoDTO.getNewBillingAddressLine1());
				billingAddressInfo.setAddressLine2(billingInfoDTO.getNewBillingAddressLine2());
				billingAddressInfo.setCity(billingInfoDTO.getNewBillingCity());
				billingAddressInfo.setState(billingInfoDTO.getNewBillingState());
				billingAddressInfo.setPostalCode(billingInfoDTO.getNewBillingPostalCode());
			}

			// Save the updated UserAccount with new billing info and address
			userRepository.save(userAccount);

			return "Billing information updated successfully!";
		}

		// If user is not found
		return "User not found!";
	}

	public BillingInfoDTO getBillingInfo(String email) {
		// Fetch user by email
		Optional<UserAccount> optionalUser = userRepository.findByEmail(email);
		UserAccount userAccount = optionalUser.orElseThrow(() -> new RuntimeException("User not found"));

		// Get BillingInfo and BillingAddressInfo
		BillingInfo billingInfo = userAccount.getBillingInfo();
		BillingAddressInfo billingAddressInfo = userAccount.getBillingAddressInfo();

		// Create DTO instance and set values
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
