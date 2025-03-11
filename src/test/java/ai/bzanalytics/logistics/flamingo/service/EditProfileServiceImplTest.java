package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.SignUp;
import ai.bzanalytics.logistics.flamingo.dto.UserDetails;
import ai.bzanalytics.logistics.flamingo.model.RolePermission;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import ai.bzanalytics.logistics.flamingo.service.EditProfileServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

class EditProfileServiceImplTest {

	@Mock
	private UserRepository repository;

	@InjectMocks
	private EditProfileServiceImpl editProfileService;

	private UserAccount userAccount;

	private SignUp signUpDetails;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		userAccount = new UserAccount();
		userAccount.setEmail("user@example.com");
		userAccount.setFirstName("John");
		userAccount.setLastName("Doe");
		userAccount.setPassword("password123");

		signUpDetails = new SignUp();
		signUpDetails.setFirstName("Jane");
		signUpDetails.setLastName("Smith");
		signUpDetails.setPassword("newpassword123");
	}

	@Test
	void testUpdateProfile_Success() {

		when(repository.findByEmail("user@example.com")).thenReturn(Optional.of(userAccount));

		boolean result = editProfileService.updateProfile("user@example.com", signUpDetails);

		assertTrue(result);
		assertEquals("Jane", userAccount.getFirstName());
		assertEquals("Smith", userAccount.getLastName());
	}

	@Test
	void testUpdateProfile_UserNotFound() {

		when(repository.findByEmail("user@example.com")).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			editProfileService.updateProfile("user@example.com", signUpDetails);
		});

		assertEquals("User not found", exception.getMessage());
	}

	@Test
	void testUpdateUserAccount_Success() {

		when(repository.findByEmail("user@example.com")).thenReturn(Optional.of(userAccount));

		boolean result = editProfileService.updateUserAccount("user@example.com", signUpDetails);

		assertTrue(result);
		assertEquals("newpassword123", userAccount.getPassword());
	}

	@Test
	void testUpdateUserAccount_UserNotFound() {

		when(repository.findByEmail("user@example.com")).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			editProfileService.updateUserAccount("user@example.com", signUpDetails);
		});

		assertEquals("User not found", exception.getMessage());
	}

	@Test
	void testGetUserProfile_Success() {
		when(repository.findByEmail("user@example.com")).thenReturn(Optional.of(userAccount));

		SignUp result = editProfileService.getUserProfile("user@example.com");

		assertNotNull(result);
		assertEquals("user@example.com", result.getEmail());
		assertEquals("password123", result.getPassword());
	}

	@Test
	void testGetUserProfile_UserNotFound() {

		when(repository.findByEmail("user@example.com")).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			editProfileService.getUserProfile("user@example.com");
		});

		assertEquals("User not found", exception.getMessage());
	}

	@Test
	void testGetUserDetails_Success() {

		when(repository.findByEmail("user@example.com")).thenReturn(Optional.of(userAccount));
		RolePermission role = new RolePermission();
		role.setRoleName("Admin");

		userAccount.setRole(role);

		UserDetails result = editProfileService.getUserDetails("user@example.com");

		assertNotNull(result);
		assertEquals("John", result.getFirstName());
		assertEquals("Doe", result.getLastName());
		assertEquals("Admin", result.getRole());
	}

	@Test
	void testGetUserDetails_UserNotFound() {

		when(repository.findByEmail("user@example.com")).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			editProfileService.getUserDetails("user@example.com");
		});

		assertEquals("User not found", exception.getMessage());
	}

}
