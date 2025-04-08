package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.RolePermissionDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.RolePermission;
import ai.bzanalytics.logistics.flamingo.repo.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RolePermissionServiceImpl implements RolePermissionService {

	private final RoleRepository roleRepository;

	public void assignPermissionsToRole(Long roleId, RolePermissionDTO rolePermissionsDTO) {
		Optional<RolePermission> roleOptional = roleRepository.findById(roleId);
		if (roleOptional.isPresent()) {
			RolePermission role = roleOptional.get();
			role.setRoleName(rolePermissionsDTO.getRoleName());
			role.setHasDashboardAccess(rolePermissionsDTO.isHasDashboardAccess());
			role.setHasReportsAccess(rolePermissionsDTO.isHasReportsAccess());
			role.setHasBillingAccess(rolePermissionsDTO.isHasBillingAccess());
			role.setHasUserManagementAccess(rolePermissionsDTO.isHasUserManagementAccess());
			role.setHasSettingsAccess(rolePermissionsDTO.isHasSettingsAccess());
			role.setHasSupportAccess(rolePermissionsDTO.isHasSupportAccess());

			roleRepository.save(role);
		}
		else {
			throw new NotFoundException("Role with ID " + roleId + " not found.");
		}
	}

	public String createRoleWithPermissions(RolePermissionDTO rolePermissionsDTO) {
		Optional<RolePermission> existingRole = roleRepository.findByRoleName(rolePermissionsDTO.getRoleName());

		if (existingRole.isPresent()) {
			throw new NotFoundException("Role already exists with name: " + rolePermissionsDTO.getRoleName());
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
		throw new NotFoundException("Role not found!");
	}

	public List<RolePermissionDTO> getAllRolesWithPermissions() {
		List<RolePermission> rolePermissions = roleRepository.findAll();
		return rolePermissions.stream()
			.map(rolePermission -> new RolePermissionDTO(rolePermission.getId(), rolePermission.getRoleName(),
					rolePermission.isHasDashboardAccess(), rolePermission.isHasReportsAccess(),
					rolePermission.isHasBillingAccess(), rolePermission.isHasUserManagementAccess(),
					rolePermission.isHasSettingsAccess(), rolePermission.isHasSupportAccess()))
			.collect(Collectors.toList());
	}

	public RolePermissionDTO getById(Long id) {
		Optional<RolePermission> roleOptional = roleRepository.findById(id);
		if (roleOptional.isPresent()) {
			RolePermission rolePermission = roleOptional.get();
			return new RolePermissionDTO(rolePermission.getId(), rolePermission.getRoleName(),
					rolePermission.isHasDashboardAccess(), rolePermission.isHasReportsAccess(),
					rolePermission.isHasBillingAccess(), rolePermission.isHasUserManagementAccess(),
					rolePermission.isHasSettingsAccess(), rolePermission.isHasSupportAccess());
		} else {
			throw new NotFoundException("Role with ID " + id + " not found.");
		}
	}

}