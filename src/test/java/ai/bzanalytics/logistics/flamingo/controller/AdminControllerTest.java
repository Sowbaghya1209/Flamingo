package ai.bzanalytics.logistics.flamingo.controller;


import ai.bzanalytics.logistics.flamingo.dto.AdminDTO;
import ai.bzanalytics.logistics.flamingo.service.AdminService;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class AdminControllerTest {

    @Mock
    private AdminService adminService; // Mock the service layer

    @InjectMocks
    private AdminController adminController;
    private MockMvc mockMvc;
    private ObjectMapper objectMapper;
    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(adminController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    public void testCreateUser() throws Exception {
        AdminDTO adminDTO = new AdminDTO();
        adminDTO.setFirstName("John");
        adminDTO.setLastName("Doe");
        adminDTO.setEmail("john.doe@example.com");
        adminDTO.setRole("ADMIN");
        adminDTO.setDept("IT");

        Mockito.when(adminService.createUser(any(AdminDTO.class)))
                .thenReturn("User created successfully");

        mockMvc.perform(post("/api/admin/save")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(adminDTO)))
                .andExpect(status().isOk())
                .andExpect(content().string("User created successfully"));
    }

    @Test
    public void testEditUser() throws Exception {
        AdminDTO adminDTO = new AdminDTO();
        adminDTO.setUserId(UUID.randomUUID());
        adminDTO.setFirstName("Jane");
        adminDTO.setLastName("Doe");
        adminDTO.setEmail("jane.doe@example.com");
        adminDTO.setRole("USER");
        adminDTO.setDept("HR");

        when(adminService.editUser(any(AdminDTO.class)))
                .thenReturn("User updated successfully");

        mockMvc.perform(put("/api/admin/edit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(adminDTO)))
                .andExpect(status().isOk())
                .andExpect(content().string("User updated successfully"));
    }

    @Test
    public void testSearchUser() throws Exception {
        UUID userId = UUID.randomUUID();
        AdminDTO adminDTO = new AdminDTO();
        adminDTO.setUserId(userId);
        adminDTO.setFirstName("John");
        adminDTO.setLastName("Doe");
        adminDTO.setEmail("john.doe@example.com");
        adminDTO.setRole("ADMIN");
        adminDTO.setDept("IT");

        when(adminService.searchUserById(userId)).thenReturn(adminDTO);

        mockMvc.perform(get("/api/admin/search/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(userId.toString()))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Doe"));
    }

    @Test
    public void testDeleteUser() throws Exception {
        UUID userId = UUID.randomUUID();

        when(adminService.deleteUser(userId)).thenReturn("User deleted successfully");

        mockMvc.perform(delete("/api/admin/delete/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(content().string("User deleted successfully"));
    }

    @Test
    public void testGetAllUsers() throws Exception {
        AdminDTO adminDTO1 = new AdminDTO();
        adminDTO1.setUserId(UUID.randomUUID());
        adminDTO1.setFirstName("John");
        adminDTO1.setLastName("Doe");
        adminDTO1.setEmail("john.doe@example.com");
        adminDTO1.setRole("ADMIN");
        adminDTO1.setDept("IT");

        AdminDTO adminDTO2 = new AdminDTO();
        adminDTO2.setUserId(UUID.randomUUID());
        adminDTO2.setFirstName("Jane");
        adminDTO2.setLastName("Doe");
        adminDTO2.setEmail("jane.doe@example.com");
        adminDTO2.setRole("USER");
        adminDTO2.setDept("HR");

        List<AdminDTO> users = Arrays.asList(adminDTO1, adminDTO2);

        when(adminService.getAllUsers()).thenReturn(users);

        mockMvc.perform(get("/api/admin/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].firstName").value("John"))
                .andExpect(jsonPath("$[1].firstName").value("Jane"));
    }

    @Test
    public void testCreateUserError() throws Exception {
        AdminDTO adminDTO = new AdminDTO();
        adminDTO.setFirstName("John");
        adminDTO.setLastName("Doe");
        adminDTO.setEmail("john.doe@example.com");
        adminDTO.setRole("ADMIN");
        adminDTO.setDept("IT");


        when(adminService.createUser(any(AdminDTO.class)))
                .thenThrow(new RuntimeException("Error creating User"));

        mockMvc.perform(post("/api/admin/save")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(adminDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void testSearchUserNotFound() throws Exception {
        UUID userId = UUID.randomUUID();

       when(adminService.searchUserById(userId)).thenThrow( new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with userId: " + userId));

        mockMvc.perform(get("/api/admin/search/{userId}", userId))
                .andExpect(status().isNotFound());

    }
}

