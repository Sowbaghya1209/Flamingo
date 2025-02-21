package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.OrganizationDetailsDTO;
import ai.bzanalytics.logistics.flamingo.model.OrganizationDetails;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

class EditOrganizationDetailServiceImplTest {

	@Mock
	private UserRepository repository;

	@InjectMocks
	private EditOrganizationDetailServiceImpl editOrganizationDetailService;

	private UserAccount userAccount;

	private OrganizationDetailsDTO organizationDetailsDTO;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		userAccount = new UserAccount();
		OrganizationDetails organizationDetails = new OrganizationDetails();
		organizationDetails.setCompanyName("Company A");
		organizationDetails.setCompanyEmail("companyA@example.com");
		userAccount.setEmail("user@example.com");
		userAccount.setOrganizationDetails(organizationDetails);

		organizationDetailsDTO = new OrganizationDetailsDTO();
		organizationDetailsDTO.setCompanyName("Updated Company");
		organizationDetailsDTO.setCompanyEmail("updated@example.com");
	}

	@Test
	void testUpdateOrganization_Success() {
		when(repository.findByEmail("user@example.com")).thenReturn(Optional.of(userAccount));

		boolean result = editOrganizationDetailService.updateOrganization("user@example.com", organizationDetailsDTO);

		assertTrue(result);
		assertEquals("Updated Company", userAccount.getOrganizationDetails().getCompanyName());
		assertEquals("updated@example.com", userAccount.getOrganizationDetails().getCompanyEmail());
	}

	@Test
	void testUpdateOrganization_UserNotFound() {

		when(repository.findByEmail("user@example.com")).thenReturn(Optional.empty());
		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			editOrganizationDetailService.updateOrganization("user@example.com", organizationDetailsDTO);
		});

		assertEquals("User not found", exception.getMessage());
	}

	@Test
	void testGetOrganizationDetails_Success() {
		when(repository.findByEmail("user@example.com")).thenReturn(Optional.of(userAccount));

		OrganizationDetailsDTO result = editOrganizationDetailService.getOrganizationDetails("user@example.com");

		assertNotNull(result);
		assertEquals("Company A", result.getCompanyName());
		assertEquals("companyA@example.com", result.getCompanyEmail());
	}

	@Test
	void testGetOrganizationDetails_UserNotFound() {

		when(repository.findByEmail("user@example.com")).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			editOrganizationDetailService.getOrganizationDetails("user@example.com");
		});

		assertEquals("User not found", exception.getMessage());
	}

	@Test
	void testGetOrganizationDetails_OrganizationNotFound() {

		when(repository.findByEmail("user@example.com")).thenReturn(Optional.of(userAccount));
		userAccount.setOrganizationDetails(null);

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			editOrganizationDetailService.getOrganizationDetails("user@example.com");
		});

		assertEquals("Organization details not found for this user", exception.getMessage());
	}

}
