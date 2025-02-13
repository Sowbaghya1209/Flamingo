package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.security.JwtAuthenticationFilter;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
import ai.bzanalytics.logistics.flamingo.service.GateOutService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class GateOutControllerTest {

	private MockMvc mockMvc;

	@Mock
	private GateOutService gateOutService;

	@Mock
	private ContainerService containerService;

	@Mock
	private JwtAuthenticationFilter jwtFilter;

	@InjectMocks
	private GateOutController gateOutController;

	@BeforeEach
	public void setUp() {
		mockMvc = MockMvcBuilders.standaloneSetup(gateOutController).build();
		SecurityContextHolder.getContext()
			.setAuthentication(new UsernamePasswordAuthenticationToken("user", "", Collections.emptyList()));

	}

	@Test
	void testSaveGateOutData() throws Exception { // Prepare a GateOutDTO
		GateOutDTO gateOutDTO = new GateOutDTO();
		gateOutDTO.setVesselName("Vessel 123");
		gateOutDTO.setVoyageNumber("V123");
		gateOutDTO.setGateOutDate(LocalDate.of(2025, 2, 10));
		gateOutDTO.setStuffing("Stuffing details");
		gateOutDTO.setTemp("25");

		gateOutDTO.setStatus("Completed");

		when(gateOutService.saveGateOutData(any(GateOutDTO.class))).thenReturn("GateOut data saved successfully!");

		mockMvc.perform(post("/api/gateout/save").contentType(MediaType.APPLICATION_JSON)
			.content(
					"{\"vesselName\":\"Vessel 123\",\"voyageNumber\":\"V123\",\"gateOutDate\":\"10-02-2025\",\"stuffing\":\"Stuffing details\",\"temp\":\"25\",\"status\":\"Completed\"}"))
			.andExpect(status().isOk()) // Verify status is OK (200)
			.andExpect(content().string("GateOut data saved successfully!"));

		verify(gateOutService, times(1)).saveGateOutData(any(GateOutDTO.class));
	}

	@Test
	void testGetContainerById() throws Exception {
		ContainerDTO containerDTO = new ContainerDTO();
		containerDTO.setContainerId("123");
		containerDTO.setVendorName("Vendor A");
		containerDTO.setManufacturedDate(LocalDate.of(2020, 5, 20));
		containerDTO.setStatus("Active");
		containerDTO.setSize("20ft");
		containerDTO.setConstructionMaterial("Steel");

		when(containerService.getContainerById("123")).thenReturn(Optional.of(containerDTO));

		mockMvc.perform(get("/api/gateout/123"))
			.andExpect(status().isOk()) // Verify status is OK (200)
			.andExpect(jsonPath("$.containerId").value("123"))
			.andExpect(jsonPath("$.vendorName").value("Vendor A"))
			.andExpect(jsonPath("$.manufacturedDate").value("20-05-2020"))
			.andExpect(jsonPath("$.status").value("Active"))
			.andExpect(jsonPath("$.size").value("20ft"))
			.andExpect(jsonPath("$.constructionMaterial").value("Steel"));

		verify(containerService, times(1)).getContainerById("123");
	}

	@Test
	void testGetContainerById_NotFound() throws Exception {
		when(containerService.getContainerById("999")).thenReturn(Optional.empty());

		mockMvc.perform(get("/api/gateout/999"))
			.andExpect(status().isNotFound())
			.andExpect(status().reason("404 NOT_FOUND \"Container with ID 999 not found\""));
		verify(containerService, times(1)).getContainerById("999");
	}

}
