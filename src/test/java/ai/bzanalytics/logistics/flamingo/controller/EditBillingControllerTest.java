package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.BillingInfoDTO;
import ai.bzanalytics.logistics.flamingo.service.EditBillingService;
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


public class EditBillingControllerTest {


    @InjectMocks
    private EditBillingController controller;


    @Mock
    private EditBillingService editBillingService;


    private MockMvc mockMvc;


    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }


    @Test
    void testUpdateBillingInfo_ShouldReturnSuccess_WhenUpdateIsSuccessful() throws Exception {

        Long orgId = 1L;
        BillingInfoDTO billingInfoDTO = new BillingInfoDTO();
        billingInfoDTO.setCardNo("1234567890123456");
        billingInfoDTO.setExpirationMonth("12");
        billingInfoDTO.setExpirationYear("2025");
        billingInfoDTO.setSecurityCode("123");
        billingInfoDTO.setCardHolderName("John Doe");


        when(editBillingService.updateBillingInfo(orgId, billingInfoDTO)).thenReturn("Billing information updated successfully!");


        mockMvc.perform(put("/api/user/update-billing-info/{orgId}", orgId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cardNo\":\"1234567890123456\",\"expirationMonth\":12,\"expirationYear\":2025,\"securityCode\":\"123\",\"cardHolderName\":\"John Doe\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Billing information updated successfully!"));
    }






    @Test
    void testGetBillingInfo_ShouldReturnBillingInfo_WhenOrgExists() throws Exception {

        Long orgId = 1L;
        BillingInfoDTO billingInfoDTO = new BillingInfoDTO();
        billingInfoDTO.setCardNo("1234567890123456");
        billingInfoDTO.setExpirationMonth("12");
        billingInfoDTO.setExpirationYear("2025");
        billingInfoDTO.setSecurityCode("123");
        billingInfoDTO.setCardHolderName("John Doe");


        when(editBillingService.getBillingInfo(orgId)).thenReturn(billingInfoDTO);

        mockMvc.perform(get("/api/user/billingInfo/{orgId}", orgId))
                .andExpect(status().isOk());
    }


    @Test
    void testGetBillingInfo_ShouldReturnError_WhenOrgNotFound() throws Exception {
        Long orgId = 999L;
        when(editBillingService.getBillingInfo(orgId)).thenThrow(new RuntimeException("User not found"));

        mockMvc.perform(get("/api/user/billingInfo/{orgId}", orgId))
                .andExpect(status().isNotFound());
    }
}

