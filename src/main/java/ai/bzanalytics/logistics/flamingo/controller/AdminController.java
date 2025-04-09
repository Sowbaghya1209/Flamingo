package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.AdminDTO;
import ai.bzanalytics.logistics.flamingo.service.AdminService;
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
import java.util.UUID;

@Tag(name = "Admin Management-v1", description = "Operations related to Admin management")
@RestController
@RequestMapping("/api/V1/admin")
@RequiredArgsConstructor
@CrossOrigin
public class AdminController {

	private final AdminService adminService;

	@PostMapping("/save")
	@Operation(
			summary = "Create User",
			description = "Create a new user by providing admin details."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "User created successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)

	public String createUser(@RequestBody AdminDTO adminDTO) {
		try {
			return adminService.createUser(adminDTO);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error creating User: " + e.getMessage());
		}
	}

	@PutMapping("/edit")
	@Operation(
			summary = "Edit User",
			description = "Edit details of an existing user."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "User edited successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)

	public String editUser(@RequestBody AdminDTO details) {
		try {
			return adminService.editUser(details);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error editing user: " + e.getMessage());
		}
	}

	@GetMapping("/search/{userId}")
	@Operation(
			summary = "Search User by ID",
			description = "Search for a user by their unique ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "User found",
			content = @Content(schema = @Schema(implementation = AdminDTO.class))
	)

	public AdminDTO searchUser(@PathVariable UUID userId) {
		try {
			return adminService.searchUserById(userId);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,
					"User not found with userId: " + userId);
		}
	}

	@DeleteMapping("/delete/{userId}")
	@Operation(
			summary = "Delete User",
			description = "Delete a user by their unique ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "User deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)

	public String deleteUser(@PathVariable UUID userId) {
		try {
			return adminService.deleteUser(userId);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error deleting user with userId: " + userId);
		}
	}

	@GetMapping("/all")
	@Operation(
			summary = "Get All Users",
			description = "Fetch all users."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Users retrieved successfully",
			content = @Content(schema = @Schema(implementation = List.class))
	)

	public List<AdminDTO> getAllUsers() {
		try {
			return adminService.getAllUsers();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error fetching users: " + e.getMessage());
		}
	}
}
