package ai.bzanalytics.logistics.flamingo.controller;


import ai.bzanalytics.logistics.flamingo.dto.OrganizationDetailsDTO;
import ai.bzanalytics.logistics.flamingo.service.EditOrganizationDetailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;


import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


public class EditOrganizationDetailsControllerTest {


    @InjectMocks
    private EditOrganizationDetailsController controller;


    @Mock
    private EditOrganizationDetailService editOrganizationDetailService;


    private MockMvc mockMvc;


    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }


    @Test
    void testUpdateOrganizationDetails_ShouldReturnSuccess_WhenUpdateIsSuccessful() throws Exception {
        String email = "test@example.com";
        OrganizationDetailsDTO organizationDetailsDTO = new OrganizationDetailsDTO();
        organizationDetailsDTO.setCompanyName("Test Company");
        organizationDetailsDTO.setCompanyEmail("company@example.com");


        when(editOrganizationDetailService.updateOrganization(email, organizationDetailsDTO)).thenReturn(true);


        mockMvc.perform(put("/api/user/update-organization-details/{email}", email)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"companyName\":\"Test Company\", \"companyEmail\":\"company@example.com\"}"))
        ;
    }


    @Test
    void testUpdateOrganizationDetails_ShouldReturnFailure_WhenUpdateFails() throws Exception {


        String email = "test@example.com";
        OrganizationDetailsDTO organizationDetailsDTO = new OrganizationDetailsDTO();
        organizationDetailsDTO.setCompanyName("Test Company");
        organizationDetailsDTO.setCompanyEmail("company@example.com");


        when(editOrganizationDetailService.updateOrganization(email, organizationDetailsDTO)).thenReturn(false);


        mockMvc.perform(put("/api/user/update-organization-details/{email}", email)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"companyName\":\"Test Company\", \"companyEmail\":\"company@example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("User not found or update failed!"));
    }


    @Test
    void testGetOrganizationDetails_ShouldReturnDetails_WhenUserExists() throws Exception {


        String email = "test@example.com";
        OrganizationDetailsDTO organizationDetailsDTO = new OrganizationDetailsDTO();
        organizationDetailsDTO.setCompanyName("Test Company");
        organizationDetailsDTO.setCompanyEmail("company@example.com");


        when(editOrganizationDetailService.getOrganizationDetails(email)).thenReturn(organizationDetailsDTO);


        mockMvc.perform(get("/api/user/orgDetails/{email}", email))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.companyName").value("Test Company"))
                .andExpect(jsonPath("$.companyEmail").value("company@example.com"));
    }


    @Test
    void testGetOrganizationDetails_ShouldReturnBadRequest_WhenUserNotFound() throws Exception {


        String email = "nonexistent@example.com";
        when(editOrganizationDetailService.getOrganizationDetails(email)).thenThrow(new RuntimeException("User not found"));
        mockMvc.perform(get("/api/user/orgDetails/{email}", email))
                .andExpect(status().isBadRequest());
    }
}
