package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.AdminDTO;
import ai.bzanalytics.logistics.flamingo.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

	private AdminService adminService;

	// Endpoint to create a new user
	@PostMapping("/create")
	public String createUser(@RequestBody AdminDTO details) {
		return adminService.createUser(details);
	}

	// Endpoint to edit an existing user
	@PutMapping("/edit")
	public String editUser(@RequestBody AdminDTO details) {
		return adminService.editUser(details);
	}

	// Endpoint to view a user by email
	@GetMapping("/view/{email}")
	public AdminDTO viewUser(@PathVariable String email) {
		return adminService.viewUser(email);
	}

	// Endpoint to delete a user by email
	@DeleteMapping("/delete/{email}")
	public String deleteUser(@PathVariable String email) {
		return adminService.deleteUser(email);
	}

	// Endpoint to get a list of all users
	@GetMapping("/all")
	public List<AdminDTO> getAllUsers() {
		return adminService.getAllUsers();
	}

}
