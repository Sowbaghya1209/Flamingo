package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.BillingInfoDTO;
import ai.bzanalytics.logistics.flamingo.model.*;
import ai.bzanalytics.logistics.flamingo.repo.OrganizationDetailsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EditBillingServiceImplTest {

	@Mock
	private OrganizationDetailsRepository detailsRepository;

	@InjectMocks
	private EditBillingServiceImpl editBillingService;

	private OrganizationDetails organizationDetails;

	private BillingInfoDTO billingInfoDTO;

	private BillingInfo billingInfo;

	private BillingAddressInfo billingAddressInfo;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		billingInfo = new BillingInfo();
		billingInfo.setCardNumber("1234567890123456");
		billingInfo.setCardExpiryMonth("12");
		billingInfo.setCardExpiryYear("2025");
		billingInfo.setCardCVV("123");
		billingInfo.setCardHolderName("John Doe");

		billingAddressInfo = new BillingAddressInfo();
		billingAddressInfo.setCountry("USA");
		billingAddressInfo.setAddressLine1("123 Main St");
		billingAddressInfo.setAddressLine2("Apt 4B");
		billingAddressInfo.setCity("New York");
		billingAddressInfo.setState("NY");
		billingAddressInfo.setPostalCode("10001");

		organizationDetails = new OrganizationDetails();
		organizationDetails.setBillingInfo(billingInfo);
		organizationDetails.setBillingAddressInfo(billingAddressInfo);
	}

	@Test
	void testUpdateBillingInfo_Success() {
		Long orgId = 1L;

		billingInfoDTO = new BillingInfoDTO();
		billingInfoDTO.setCardNo("9876543210987654");
		billingInfoDTO.setExpirationMonth("06");
		billingInfoDTO.setExpirationYear("2026");
		billingInfoDTO.setSecurityCode("456");
		billingInfoDTO.setCardHolderName("Jane Smith");
		billingInfoDTO.setNewBillingCountry("Canada");
		billingInfoDTO.setNewBillingAddressLine1("456 Another St");
		billingInfoDTO.setNewBillingAddressLine2("Suite 10");
		billingInfoDTO.setNewBillingCity("Toronto");
		billingInfoDTO.setNewBillingState("ON");
		billingInfoDTO.setNewBillingPostalCode("M5A 1A1");

		when(detailsRepository.findById(orgId)).thenReturn(Optional.of(organizationDetails));

		String result = editBillingService.updateBillingInfo(orgId, billingInfoDTO);

		assertEquals("Billing information updated successfully!", result);
		verify(detailsRepository, times(1)).save(organizationDetails);

		assertEquals("9876543210987654", organizationDetails.getBillingInfo().getCardNumber());
		assertEquals("456", organizationDetails.getBillingInfo().getCardCVV());
		assertEquals("Canada", organizationDetails.getBillingAddressInfo().getCountry());
		assertEquals("456 Another St", organizationDetails.getBillingAddressInfo().getAddressLine1());
	}

	@Test
	void testUpdateBillingInfo_UserNotFound() {
		Long orgId = 1L;

		when(detailsRepository.findById(orgId)).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			editBillingService.updateBillingInfo(orgId, billingInfoDTO);
		});
		assertEquals("User not found", exception.getMessage());
	}

	@Test
	void testGetBillingInfo_Success() {
		Long orgId = 1L;

		when(detailsRepository.findById(orgId)).thenReturn(Optional.of(organizationDetails));

		BillingInfoDTO result = editBillingService.getBillingInfo(orgId);

		assertNotNull(result);
		assertEquals("1234567890123456", result.getCardNo());
		assertEquals("12", result.getExpirationMonth());
		assertEquals("2025", result.getExpirationYear());
		assertEquals("123", result.getSecurityCode());
		assertEquals("John Doe", result.getCardHolderName());
		assertEquals("USA", result.getNewBillingCountry());
		assertEquals("123 Main St", result.getNewBillingAddressLine1());
	}

	@Test
	void testGetBillingInfo_UserNotFound() {
		Long orgId = 1L;

		when(detailsRepository.findById(orgId)).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			editBillingService.getBillingInfo(orgId);
		});

		assertEquals("User not found", exception.getMessage());
	}

}
