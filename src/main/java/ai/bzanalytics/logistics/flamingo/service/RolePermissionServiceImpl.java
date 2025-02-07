package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.RolePermissionDTO;
import ai.bzanalytics.logistics.flamingo.model.RolePermission;
import ai.bzanalytics.logistics.flamingo.repo.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RolePermissionServiceImpl implements RolePermissionService {

	private RoleRepository roleRepository;

	public void assignPermissionsToRole(Long roleId, RolePermissionDTO rolePermissionsDTO) {
		Optional<RolePermission> roleOptional = roleRepository.findById(roleId);
		if (roleOptional.isPresent()) {
			RolePermission role = roleOptional.get();
			role.setRoleName(rolePermissionsDTO.getRoleName()); // Set the role name
			role.setHasDashboardAccess(rolePermissionsDTO.isHasDashboardAccess());
			role.setHasReportsAccess(rolePermissionsDTO.isHasReportsAccess());
			role.setHasBillingAccess(rolePermissionsDTO.isHasBillingAccess());
			role.setHasUserManagementAccess(rolePermissionsDTO.isHasUserManagementAccess());
			role.setHasSettingsAccess(rolePermissionsDTO.isHasSettingsAccess());
			role.setHasSupportAccess(rolePermissionsDTO.isHasSupportAccess());

			roleRepository.save(role); // Save the role with updated permissions
		}
		else {
			throw new RuntimeException("Role with ID " + roleId + " not found.");
		}
	}

	public String createRoleWithPermissions(RolePermissionDTO rolePermissionsDTO) {
		// Use the builder pattern to create a new RolePermission object
		RolePermission role = RolePermission.builder()
			.roleName(rolePermissionsDTO.getRoleName()) // Set the role name
			.hasDashboardAccess(rolePermissionsDTO.isHasDashboardAccess())
			.hasReportsAccess(rolePermissionsDTO.isHasReportsAccess())
			.hasBillingAccess(rolePermissionsDTO.isHasBillingAccess())
			.hasUserManagementAccess(rolePermissionsDTO.isHasUserManagementAccess())
			.hasSettingsAccess(rolePermissionsDTO.isHasSettingsAccess())
			.hasSupportAccess(rolePermissionsDTO.isHasSupportAccess())
			.build(); // Build the object using the builder

		// Save the new role with permissions
		roleRepository.save(role);

		return "Role with Permission saved successfully!";
	}

}
