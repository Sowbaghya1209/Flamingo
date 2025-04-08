package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.RolePermissionDTO;

import java.util.List;

public interface RolePermissionService {

	public void assignPermissionsToRole(Long roleId, RolePermissionDTO rolePermissionsDTO);

	public String createRoleWithPermissions(RolePermissionDTO rolePermissionsDTO);

	public String deleteRolePermissionsById(Long id);

	public List<RolePermissionDTO> getAllRolesWithPermissions();
	public RolePermissionDTO getById(Long id);

}
