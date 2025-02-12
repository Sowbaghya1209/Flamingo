package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionMaterialsDTO;
import ai.bzanalytics.logistics.flamingo.dto.RolePermissionDTO;
import ai.bzanalytics.logistics.flamingo.dto.TrailerMovementDTO;
import ai.bzanalytics.logistics.flamingo.model.ConstructionMaterials;
import ai.bzanalytics.logistics.flamingo.model.RolePermission;
import ai.bzanalytics.logistics.flamingo.model.TrailerMovement;
import ai.bzanalytics.logistics.flamingo.repo.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RolePermissionServiceImpl implements RolePermissionService {

	final private RoleRepository roleRepository;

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

			roleRepository.save(role);
		}
		else {
			throw new RuntimeException("Role with ID " + roleId + " not found.");
		}
	}

	public String createRoleWithPermissions(RolePermissionDTO rolePermissionsDTO) {
		Optional<RolePermission> existingRole = roleRepository.findByRoleName(rolePermissionsDTO.getRoleName());

		if (existingRole.isPresent()) {
			throw new IllegalArgumentException("Role already exists with name: " + rolePermissionsDTO.getRoleName());
		}
		RolePermission role = RolePermission.builder()
				.roleName(rolePermissionsDTO.getRoleName())
				.hasDashboardAccess(rolePermissionsDTO.isHasDashboardAccess())
				.hasReportsAccess(rolePermissionsDTO.isHasReportsAccess())
				.hasBillingAccess(rolePermissionsDTO.isHasBillingAccess())
				.hasUserManagementAccess(rolePermissionsDTO.isHasUserManagementAccess())
				.hasSettingsAccess(rolePermissionsDTO.isHasSettingsAccess())
				.hasSupportAccess(rolePermissionsDTO.isHasSupportAccess())
				.build();
		roleRepository.save(role);
		return "Role with Permission saved successfully!";
	}


	public String deleteRolePermissionsById(Long id) {
		if (roleRepository.existsById(id)) {
			roleRepository.deleteById(id);
			return "Role deleted successfully!";
		}
		return "Role not found!";
	}

	public List<RolePermissionDTO> getAllRolesWithPermissions() {
		List<RolePermission> rolePermissions = roleRepository.findAll();
		return rolePermissions.stream()
				.map(rolePermission -> new RolePermissionDTO(rolePermission.getId(),
						rolePermission.getRoleName(),rolePermission.isHasDashboardAccess(),rolePermission.isHasReportsAccess(),rolePermission.isHasBillingAccess(),rolePermission.isHasUserManagementAccess(),rolePermission.isHasSettingsAccess(),rolePermission.isHasSupportAccess()))
				.collect(Collectors.toList());
	}


}