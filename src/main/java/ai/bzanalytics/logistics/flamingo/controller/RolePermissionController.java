package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.RolePermissionDTO;
import ai.bzanalytics.logistics.flamingo.model.RolePermission;
import ai.bzanalytics.logistics.flamingo.service.RolePermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roles")
public class RolePermissionController {

	@Autowired
	private RolePermissionService roleService;

	@PostMapping("/create")
	public String createRole(@RequestBody RolePermissionDTO rolePermissionsDTO) {
		try {
			return roleService.createRoleWithPermissions(rolePermissionsDTO);

		}
		catch (Exception e) {
			return "Error creating role ";
		}
	}

	@PutMapping("/{roleId}/permissions")
	public String assignPermissionsToRole(@PathVariable Long roleId,
			@RequestBody RolePermissionDTO rolePermissionsDTO) {

		try {
			roleService.assignPermissionsToRole(roleId, rolePermissionsDTO);
			return "Permissions assigned successfully to role with ID: ";

		}
		catch (Exception e) {
			return "Error assigning permissions: " + e.getMessage();
		}
	}

}
