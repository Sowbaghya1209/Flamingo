package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.RolePermissionDTO;
import ai.bzanalytics.logistics.flamingo.service.RolePermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "Role Permissions-v1", description = "Operations related to Role and Permissions")
@RestController
@RequestMapping("/api/V1/roles")
@RequiredArgsConstructor
@CrossOrigin
public class RolePermissionController {

	private final RolePermissionService roleService;

	@PostMapping("/create")
	@Operation(
			summary = "Create Role with Permissions",
			description = "Create a new role with associated permissions."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Role created successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String createRole(@RequestBody RolePermissionDTO rolePermissionsDTO) {
		try {
			return roleService.createRoleWithPermissions(rolePermissionsDTO);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Role already exists with name: " + e.getMessage());
		}
	}

	@PutMapping("/permissions/{roleId}")
	@Operation(
			summary = "Assign Permissions to Role",
			description = "Assign permissions to an existing role."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Permissions assigned successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String assignPermissionsToRole(@PathVariable Long roleId,
										  @RequestBody RolePermissionDTO rolePermissionsDTO) {
		try {
			roleService.assignPermissionsToRole(roleId, rolePermissionsDTO);
			return "Permissions assigned successfully to role with ID: " + roleId;
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error assigning permissions: " + e.getMessage());
		}
	}

	@DeleteMapping("/delete/{roleId}")
	@Operation(
			summary = "Delete Role and Permissions",
			description = "Delete a role and its associated permissions by role ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Role and permissions deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)

	public String deleteRolePermissionsById(@PathVariable Long roleId) {
		try {
			return roleService.deleteRolePermissionsById(roleId);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error deleting role: " + e.getMessage());
		}
	}

	@GetMapping
	@Operation(
			summary = "Get All Roles with Permissions",
			description = "Retrieve all roles with their associated permissions."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Roles and permissions retrieved successfully",
			content = @Content(schema = @Schema(implementation = List.class))
	)

	public List<RolePermissionDTO> getAllRolesWithPermissions() {
		try {
			return roleService.getAllRolesWithPermissions();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error getting all roles: " + e.getMessage());
		}
	}

	@GetMapping("/{roleId}")
	@Operation(
			summary = "Get Role by ID",
			description = "Retrieve a specific role and its associated permissions by role ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Role and permissions retrieved successfully",
			content = @Content(schema = @Schema(implementation = RolePermissionDTO.class))
	)
	public RolePermissionDTO getRoleById(@PathVariable Long roleId) {
		try {
			return roleService.getById(roleId);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error retrieving role with ID " + roleId + ": " + e.getMessage());
		}
	}
}
