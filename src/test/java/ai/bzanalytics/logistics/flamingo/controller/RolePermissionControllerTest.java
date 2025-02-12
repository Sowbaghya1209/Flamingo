package ai.bzanalytics.logistics.flamingo.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import ai.bzanalytics.logistics.flamingo.dto.RolePermissionDTO;
import ai.bzanalytics.logistics.flamingo.service.RolePermissionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;


@ExtendWith(MockitoExtension.class)
public class RolePermissionControllerTest {

    @Mock
    private RolePermissionService roleService;

    @InjectMocks
    private RolePermissionController rolePermissionController;

    @Autowired
    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(rolePermissionController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testCreateRole() throws Exception {
        // Prepare mock data
        RolePermissionDTO rolePermissionDTO = new RolePermissionDTO();
        rolePermissionDTO.setRoleName("Admin");
        rolePermissionDTO.setHasDashboardAccess(true);

        // Mock service behavior
        when(roleService.createRoleWithPermissions(any(RolePermissionDTO.class))).thenReturn("Role created successfully");

        // Perform POST request
        mockMvc.perform(post("/api/roles/create")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(rolePermissionDTO)))
                .andExpect(status().isOk())
                .andExpect(content().string("Role created successfully"));

        // Verify service method was called
        verify(roleService, times(1)).createRoleWithPermissions(any(RolePermissionDTO.class));
    }

    @Test
    void testAssignPermissionsToRole() throws Exception {
        // Prepare mock data
        Long roleId = 1L;
        RolePermissionDTO rolePermissionDTO = new RolePermissionDTO();
        rolePermissionDTO.setRoleName("Admin");
        rolePermissionDTO.setHasReportsAccess(true);

        // Mock service behavior
        doNothing().when(roleService).assignPermissionsToRole(anyLong(), any(RolePermissionDTO.class));

        // Perform PUT request
        mockMvc.perform(put("/api/roles/permissions/{roleId}", roleId)
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(rolePermissionDTO)))
                .andExpect(status().isOk())
                .andExpect(content().string("Permissions assigned successfully to role with ID: " + roleId));

        // Verify service method was called
        verify(roleService, times(1)).assignPermissionsToRole(eq(roleId), any(RolePermissionDTO.class));
    }

    @Test
    void testDeleteRolePermissionsById() throws Exception {
        // Prepare mock data
        Long roleId = 1L;

        // Mock service behavior
        when(roleService.deleteRolePermissionsById(roleId)).thenReturn("Role permissions deleted successfully");

        // Perform DELETE request
        mockMvc.perform(delete("/api/roles/delete/{roleId}", roleId))
                .andExpect(status().isOk())
                .andExpect(content().string("Role permissions deleted successfully"));

        // Verify service method was called
        verify(roleService, times(1)).deleteRolePermissionsById(roleId);
    }

    @Test
    void testGetAllRolesWithPermissions() throws Exception {
        // Prepare mock data
        RolePermissionDTO role1 = new RolePermissionDTO();
        role1.setRoleName("Admin");
        role1.setHasDashboardAccess(true);

        RolePermissionDTO role2 = new RolePermissionDTO();
        role2.setRoleName("User");
        role2.setHasReportsAccess(true);

        List<RolePermissionDTO> roles = Arrays.asList(role1, role2);

        // Mock service behavior
        when(roleService.getAllRolesWithPermissions()).thenReturn(roles);

        // Perform GET request
        mockMvc.perform(get("/api/roles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].roleName").value("Admin"))
                .andExpect(jsonPath("$[1].roleName").value("User"));

        // Verify service method was called
        verify(roleService, times(1)).getAllRolesWithPermissions();
    }

    @Test
    void testCreateRoleException() throws Exception {
        // Prepare mock data
        RolePermissionDTO rolePermissionDTO = new RolePermissionDTO();
        rolePermissionDTO.setRoleName("Admin");

        when(roleService.createRoleWithPermissions(any(RolePermissionDTO.class)))
                .thenThrow(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role already exists with name: Admin"));

       mockMvc.perform(post("/api/roles/create")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(rolePermissionDTO)))
                .andExpect(status().isBadRequest());
       verify(roleService, times(1)).createRoleWithPermissions(any(RolePermissionDTO.class));
    }
}
