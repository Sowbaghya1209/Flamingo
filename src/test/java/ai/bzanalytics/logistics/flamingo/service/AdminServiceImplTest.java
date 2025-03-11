package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.AdminDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.RolePermission;
import ai.bzanalytics.logistics.flamingo.model.Status;
import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import ai.bzanalytics.logistics.flamingo.repo.RoleRepository;
import ai.bzanalytics.logistics.flamingo.repo.StatusRepository;
import ai.bzanalytics.logistics.flamingo.repo.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminServiceImplTest {

	@Mock
	private UserRepository userRepository;

	@Mock
	private StatusRepository statusRepository;

	@Mock
	private RoleRepository rolePermissionRepository;

	@Mock
	private EmailService emailService;

	@InjectMocks
	private AdminServiceImpl adminService;

	private AdminDTO adminDTO;

	private UserAccount userAccount;

	private RolePermission rolePermission;

	@BeforeEach
	void setUp() {
		Status unverifiedStatus = new Status();
		unverifiedStatus.setName("UNVERIFIED");
		rolePermission = new RolePermission();
		rolePermission.setRoleName("Viewer");

		adminDTO = new AdminDTO();
		adminDTO.setEmail("test@example.com");
		adminDTO.setFirstName("John");
		adminDTO.setLastName("Doe");
		adminDTO.setRole("Admin");
		adminDTO.setDept("Engineering");

		userAccount = new UserAccount();
		userAccount.setUserId(UUID.randomUUID());
		userAccount.setEmail("test@example.com");
		userAccount.setFirstName("John");
		userAccount.setLastName("Doe");
		userAccount.setRole(rolePermission);
		userAccount.setStatus(unverifiedStatus);

	}

	@Test
	void testCreateUser_Success() {

		when(userRepository.findByEmail(adminDTO.getEmail())).thenReturn(Optional.empty());
		when(rolePermissionRepository.findByRoleName(adminDTO.getRole())).thenReturn(Optional.of(rolePermission));

		String result = adminService.createUser(adminDTO);

		assertEquals("User created successfully!", result);
		verify(userRepository).save(any(UserAccount.class));
		verify(emailService).sendPasswordEmail(eq(adminDTO.getEmail()), anyString());
	}

	@Test
	void testCreateUser_EmailAlreadyExists() {
		when(userRepository.findByEmail(adminDTO.getEmail())).thenReturn(Optional.of(userAccount));

		assertThrows(NotFoundException.class, () -> {
			adminService.createUser(adminDTO);
		});

		verify(userRepository, never()).save(any(UserAccount.class));
	}

	@Test
	void testEditUser_Success() {

		when(userRepository.findByEmail(adminDTO.getEmail())).thenReturn(Optional.of(userAccount));
		when(rolePermissionRepository.findByRoleName(adminDTO.getRole())).thenReturn(Optional.of(rolePermission));
		String result = adminService.editUser(adminDTO);

		assertEquals("User updated successfully!", result);
		verify(userRepository).save(userAccount);
	}

	@Test
	void testEditUser_UserNotFound() {

		when(userRepository.findByEmail(adminDTO.getEmail())).thenReturn(Optional.empty());

		// Act & Assert
		assertThrows(NotFoundException.class, () -> {
			adminService.editUser(adminDTO);
		});
		verify(userRepository, never()).save(any(UserAccount.class));
	}

	@Test
	void testSearchUserById_Success() {
		UUID userId = UUID.randomUUID();
		userAccount.setUserId(userId);
		when(userRepository.findByUserId(userId)).thenReturn(Optional.of(userAccount));

		AdminDTO result = adminService.searchUserById(userId);

		assertNotNull(result);
		assertEquals(userAccount.getEmail(), result.getEmail());
		assertEquals(userAccount.getFirstName(), result.getFirstName());
		assertEquals(userAccount.getLastName(), result.getLastName());
	}

	@Test
	void testSearchUserById_UserNotFound() {

		UUID userId = UUID.randomUUID();
		when(userRepository.findByUserId(userId)).thenReturn(Optional.empty());

		assertThrows(RuntimeException.class, () -> adminService.searchUserById(userId));
	}

	@Test
	void testDeleteUser_Success() {

		UUID userId = UUID.randomUUID();
		when(userRepository.findByUserId(userId)).thenReturn(Optional.of(userAccount));

		String result = adminService.deleteUser(userId);

		assertEquals("User deleted successfully!", result);
		verify(userRepository).delete(userAccount);
	}

	@Test
	void testDeleteUser_UserNotFound() {

		UUID userId = UUID.randomUUID();
		when(userRepository.findByUserId(userId)).thenReturn(Optional.empty());


		assertThrows(NotFoundException.class, () -> {
			adminService.deleteUser(userId);
		});

		verify(userRepository, never()).delete(any(UserAccount.class));
	}

	@Test
	void testGetAllUsers() {

		Status unverifiedStatus = new Status();
		unverifiedStatus.setName("UNVERIFIED");

		RolePermission role = new RolePermission();
		role.setRoleName("Viewer");

		UserAccount anotherUser = new UserAccount();
		anotherUser.setUserId(UUID.randomUUID());
		anotherUser.setEmail("anotheruser@example.com");
		anotherUser.setRole(role);
		anotherUser.setStatus(unverifiedStatus);
		when(userRepository.findAll()).thenReturn(List.of(userAccount, anotherUser));
		List<AdminDTO> result = adminService.getAllUsers();

		assertNotNull(result);
		assertEquals(2, result.size());
	}

}
