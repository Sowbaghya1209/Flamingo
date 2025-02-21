package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.RolePermissionDTO;
import ai.bzanalytics.logistics.flamingo.service.RolePermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RolePermissionController {

	private final RolePermissionService roleService;

	@PostMapping("/create")
	public String createRole(@RequestBody RolePermissionDTO rolePermissionsDTO) {
		try {
			return roleService.createRoleWithPermissions(rolePermissionsDTO);

		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Role already exists with name:: " + e.getMessage());
		}
	}

	@PutMapping("/permissions/{roleId}")
	public String assignPermissionsToRole(@PathVariable Long roleId,
			@RequestBody RolePermissionDTO rolePermissionsDTO) {

		try {
			roleService.assignPermissionsToRole(roleId, rolePermissionsDTO);
			return "Permissions assigned successfully to role with ID: " + roleId;

		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error assigning permissions: " + e.getMessage());
		}
	}

	@DeleteMapping("/delete/{roleId}")
	public String deleteRolePermissionsById(@PathVariable Long roleId) {
		try {
			return roleService.deleteRolePermissionsById(roleId);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error deleting role: " + e.getMessage());
		}

	}

	@GetMapping
	public List<RolePermissionDTO> getAllRolesWithPermissions() {
		try {
			return roleService.getAllRolesWithPermissions();
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error getting all roles: " + e.getMessage());
		}
	}

}