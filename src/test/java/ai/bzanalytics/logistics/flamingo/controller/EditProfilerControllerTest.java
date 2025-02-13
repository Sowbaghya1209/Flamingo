package ai.bzanalytics.logistics.flamingo.controller;


import ai.bzanalytics.logistics.flamingo.dto.SignUp;
import ai.bzanalytics.logistics.flamingo.dto.UserDetails;
import ai.bzanalytics.logistics.flamingo.service.EditProfileService;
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


public class EditProfilerControllerTest {


    @InjectMocks
    private EditProfileController controller;


    @Mock
    private EditProfileService editProfileService;


    private MockMvc mockMvc;


    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }


    @Test
    void testUpdateProfile_ShouldReturnSuccess_WhenUpdateIsSuccessful() throws Exception {
        String email = "test@example.com";
        SignUp userDetails = new SignUp();
        userDetails.setFirstName("John");
        userDetails.setLastName("Doe");


        when(editProfileService.updateProfile(email, userDetails)).thenReturn(true);
        mockMvc.perform(put("/api/user/update-profile/{email}", email)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"John\", \"lastName\":\"Doe\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Profile updated successfully!"));
    }


    @Test
    void testUpdateProfile_ShouldReturnFailure_WhenUpdateFails() throws Exception {
        // Arrange
        String email = "test@example.com";
        SignUp userDetails = new SignUp();
        userDetails.setFirstName("John");
        userDetails.setLastName("Doe");


        when(editProfileService.updateProfile(email, userDetails)).thenReturn(false);
        mockMvc.perform(put("/api/user/update-profile/{email}", email)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"John\", \"lastName\":\"Doe\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("User not found or update failed!"));
    }


    @Test
    void testGetUserAccountDetails_ShouldReturnSuccess_WhenUserExists() throws Exception {
        String email = "test@example.com";
        SignUp userDetails = new SignUp();
        userDetails.setEmail(email);
        userDetails.setPassword("password123");


        when(editProfileService.getUserProfile(email)).thenReturn(userDetails);
        mockMvc.perform(get("/api/user/userAccount/{email}", email))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value(email))
                .andExpect(jsonPath("$.password").value("password123"));
    }


    @Test
    void testGetUserDetails_ShouldReturnSuccess_WhenUserExists() throws Exception {
        String email = "test@example.com";
        SignUp userDetails = new SignUp();
        userDetails.setFirstName("John");
        userDetails.setLastName("Doe");


        when(editProfileService.getUserDetails(email)).thenReturn(new UserDetails("John", "Doe", "IT", "Admin"));


        mockMvc.perform(get("/api/user/userDetails/{email}", email))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Doe"));
    }
}
