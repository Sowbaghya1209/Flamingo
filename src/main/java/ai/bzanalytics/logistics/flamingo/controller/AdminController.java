package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.AdminDTO;
import ai.bzanalytics.logistics.flamingo.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    final private AdminService adminService;

    @PostMapping("/save")
    public String createUser(@RequestBody AdminDTO adminDTO) {
        try {
            return adminService.createUser(adminDTO);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error creating User: " + e.getMessage());
        }
    }
    @PutMapping("/edit")
    public String editUser(@RequestBody AdminDTO details) {
        try {
            return adminService.editUser(details);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error editing user: " + e.getMessage());
        }
    }

    @GetMapping("/search/{userId}")
    public AdminDTO searchUser(@PathVariable UUID userId) {
        try {
            return adminService.searchUserById(userId);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with userId: " + userId);
        }
    }

    @DeleteMapping("/delete/{userId}")
    public String deleteUser(@PathVariable UUID userId) {
        try {
            return adminService.deleteUser(userId);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error deleting user with userId: " + userId);
        }
    }

    @GetMapping("/all")
    public List<AdminDTO> getAllUsers() {
        try {
            return adminService.getAllUsers();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error fetching users: " + e.getMessage());
        }
    }

}