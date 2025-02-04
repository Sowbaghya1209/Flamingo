package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.RolePermissionDTO;

public interface RolePermissionService {

	public void assignPermissionsToRole(Long roleId, RolePermissionDTO rolePermissionsDTO);

	public String createRoleWithPermissions(RolePermissionDTO rolePermissionsDTO);

}
