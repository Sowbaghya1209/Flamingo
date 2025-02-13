package ai.bzanalytics.logistics.flamingo.controller;
import ai.bzanalytics.logistics.flamingo.dto.*;
import ai.bzanalytics.logistics.flamingo.service.AccountService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.server.ResponseStatusException;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

    private MockMvc mockMvc;

    @Mock
    private AccountService accountService;

    @InjectMocks
    private UserController userController;

    private ObjectMapper objectMapper;


    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testCreateAccount() throws Exception {
        SignUp signUp = new SignUp();
        signUp.setPassword("password");
        signUp.setConfirmPassword("password");


        when(accountService.createAccount(any(SignUp.class))).thenReturn("Account created successfully!");

        mockMvc.perform(post("/api/account/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(signUp)))
                .andExpect(status().isOk())
                .andExpect(content().string("Account created successfully!"));
    }

    @Test
    void testCreateAccountPasswordMismatch() throws Exception {
        SignUp signUp = new SignUp();
        signUp.setPassword("password");
        signUp.setConfirmPassword("wrongpassword");

        mockMvc.perform(post("/api/account/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(signUp)))
                .andExpect(status().isOk())
                .andExpect(content().string("Password doesn't match"));
    }

    @Test
    void testVerifyOtp() throws Exception {
        OtpRequest otpRequest = new OtpRequest();
        otpRequest.setOtp("123456");

        when(accountService.verifyOtp(any(OtpRequest.class))).thenReturn("OTP verified successfully!");

        mockMvc.perform(post("/api/account/verify-otp")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(otpRequest)))
                .andExpect(status().isOk())
                .andExpect(content().string("OTP verified successfully!"));
    }
    @Test
    void testLoginUser() throws Exception {
        Login login = new Login();
        login.setEmail("user@example.com");
        login.setPassword("password");

        when(accountService.loginUser(any(Login.class))).thenReturn("Login successful!");

        mockMvc.perform(post("/api/account/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(login)))
                .andExpect(status().isOk())
                .andExpect(content().string("Login successful!"));
    }

    @Test
    void testIsUserExists() throws Exception {
        String email = "user@example.com";
        boolean exists = true;

        when(accountService.isUserExists(email)).thenReturn(exists);

        mockMvc.perform(get("/api/account/exists/{email}", email))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
        verify(accountService, times(1)).isUserExists(email);
    }

    @Test
    void testCreateAccountException() throws Exception {
        SignUp signUp = new SignUp();
        signUp.setPassword("password");
        signUp.setConfirmPassword("password");

        when(accountService.createAccount(any(SignUp.class)))
                .thenThrow(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error creating account"));

        mockMvc.perform(post("/api/account/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(signUp)))
                .andExpect(status().isBadRequest());
    }
}

