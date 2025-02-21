package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.RolePermissionDTO;
import ai.bzanalytics.logistics.flamingo.model.RolePermission;
import ai.bzanalytics.logistics.flamingo.repo.RoleRepository;
import ai.bzanalytics.logistics.flamingo.service.RolePermissionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class RolePermissionServiceImplTest {

	@Mock
	private RoleRepository roleRepository;

	@InjectMocks
	private RolePermissionServiceImpl rolePermissionService;

	private RolePermission rolePermission;

	private RolePermissionDTO rolePermissionDTO;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		rolePermission = new RolePermission();
		rolePermission.setId(1L);
		rolePermission.setRoleName("Admin");
		rolePermission.setHasDashboardAccess(true);
		rolePermission.setHasReportsAccess(true);
		rolePermission.setHasBillingAccess(true);
		rolePermission.setHasUserManagementAccess(true);
		rolePermission.setHasSettingsAccess(true);
		rolePermission.setHasSupportAccess(true);

		rolePermissionDTO = new RolePermissionDTO();
		rolePermissionDTO.setRoleName("Admin");
		rolePermissionDTO.setHasDashboardAccess(true);
		rolePermissionDTO.setHasReportsAccess(true);
		rolePermissionDTO.setHasBillingAccess(true);
		rolePermissionDTO.setHasUserManagementAccess(true);
		rolePermissionDTO.setHasSettingsAccess(true);
		rolePermissionDTO.setHasSupportAccess(true);
	}

	@Test
	void testAssignPermissionsToRole_Success() {

		when(roleRepository.findById(1L)).thenReturn(Optional.of(rolePermission));

		rolePermissionService.assignPermissionsToRole(1L, rolePermissionDTO);

		verify(roleRepository, times(1)).save(rolePermission);
		assertEquals("Admin", rolePermission.getRoleName());
		assertTrue(rolePermission.isHasDashboardAccess());
	}

	@Test
	void testAssignPermissionsToRole_RoleNotFound() {

		when(roleRepository.findById(1L)).thenReturn(Optional.empty());

		RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
			rolePermissionService.assignPermissionsToRole(1L, rolePermissionDTO);
		});
		assertEquals("Role with ID 1 not found.", thrown.getMessage());
	}

	@Test
	void testCreateRoleWithPermissions_Success() {

		when(roleRepository.findByRoleName("Admin")).thenReturn(Optional.empty());
		when(roleRepository.save(any(RolePermission.class))).thenReturn(rolePermission);

		String result = rolePermissionService.createRoleWithPermissions(rolePermissionDTO);

		assertEquals("Role with Permission saved successfully!", result);
		verify(roleRepository, times(1)).save(any(RolePermission.class));
	}

	@Test
	void testCreateRoleWithPermissions_RoleAlreadyExists() {

		when(roleRepository.findByRoleName("Admin")).thenReturn(Optional.of(rolePermission));

		IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> {
			rolePermissionService.createRoleWithPermissions(rolePermissionDTO);
		});
		assertEquals("Role already exists with name: Admin", thrown.getMessage());
	}

	@Test
	void testDeleteRolePermissionsById_Success() {

		when(roleRepository.existsById(1L)).thenReturn(true);

		String result = rolePermissionService.deleteRolePermissionsById(1L);

		assertEquals("Role deleted successfully!", result);
		verify(roleRepository, times(1)).deleteById(1L);
	}

	@Test
	void testDeleteRolePermissionsById_RoleNotFound() {

		when(roleRepository.existsById(1L)).thenReturn(false);

		String result = rolePermissionService.deleteRolePermissionsById(1L);

		assertEquals("Role not found!", result);
	}

	@Test
	void testGetAllRolesWithPermissions() {

		when(roleRepository.findAll()).thenReturn(Stream.of(rolePermission).collect(Collectors.toList()));

		List<RolePermissionDTO> result = rolePermissionService.getAllRolesWithPermissions();

		assertEquals(1, result.size());
		assertEquals("Admin", result.get(0).getRoleName());
	}

}
