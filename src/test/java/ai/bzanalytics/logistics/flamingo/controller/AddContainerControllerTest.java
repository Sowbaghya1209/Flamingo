package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class AddContainerControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Mock
	private ContainerService containerService;

	@InjectMocks
	private AddContainerController addContainerController;

	private ObjectMapper objectMapper;

	@BeforeEach
	void setUp() {
		objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
		mockMvc = MockMvcBuilders.standaloneSetup(addContainerController).build();
		SecurityContextHolder.getContext()
			.setAuthentication(new UsernamePasswordAuthenticationToken("user", "", Collections.emptyList()));

	}

	@Test
	public void testGetAllContainersWithJwt() throws Exception {
		// Create sample ContainerDTO data
		List<ContainerDTO> containers = List.of(
				new ContainerDTO("C001", "Vendor1", LocalDate.of(2022, 5, 1), "CSC123", "Size1", "Material1",
						"Available", "No Damage", "Grade A", "Cargo1", 5000.0, 100.0, "CHA123"),
				new ContainerDTO("C002", "Vendor2", LocalDate.of(2021, 8, 10), "CSC124", "Size2", "Material2", "In Use",
						"Minor Damage", "Grade B", "Cargo2", 6000.0, 120.0, "CHA124"));

		when(containerService.getAllContainers()).thenReturn(containers);

		mockMvc.perform(get("/api/containers").header("Authorization", "Bearer mock-jwt-token") // Simulate
																								// JWT
																								// Token
			.contentType(MediaType.APPLICATION_JSON))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].containerId").value("C001"))
			.andExpect(jsonPath("$[0].vendorName").value("Vendor1"))
			.andExpect(jsonPath("$[1].containerId").value("C002"))
			.andExpect(jsonPath("$[1].vendorName").value("Vendor2"));
	}

	@Test
	void testAddContainer() throws Exception {
		ContainerDTO containerDTO = new ContainerDTO();
		containerDTO.setContainerId("123");
		containerDTO.setVendorName("Vendor A");
		containerDTO.setManufacturedDate(LocalDate.of(2020, 5, 20));
		containerDTO.setSize("20ft");
		containerDTO.setStatus("Active");

		Mockito.when(containerService.addContainer(containerDTO)).thenReturn("Container added successfully!");

		mockMvc
			.perform(post("/api/containers/add").contentType("application/json")
				.content(objectMapper.writeValueAsString(containerDTO)))
			.andExpect(status().isOk())
			.andExpect(content().string("Container added successfully!"));

		verify(containerService, times(1)).addContainer(any(ContainerDTO.class));
	}

	@Test
	void testGetContainerById() throws Exception {

		ContainerDTO containerDTO = new ContainerDTO();
		containerDTO.setContainerId("123");
		containerDTO.setVendorName("Vendor A");
		containerDTO.setManufacturedDate(LocalDate.of(2020, 5, 20));
		containerDTO.setSize("20ft");
		containerDTO.setStatus("Active");

		Mockito.when(containerService.getContainerById("123")).thenReturn(Optional.of(containerDTO));

		mockMvc.perform(get("/api/containers/123"))
			.andExpect(status().isOk()) // Verify status is OK (200)
			.andExpect(jsonPath("$.containerId").value("123")) // Verify the container ID
			.andExpect(jsonPath("$.vendorName").value("Vendor A")) // Verify vendor name
			.andExpect(jsonPath("$.manufacturedDate").value("20-05-2020")) // Verify date
			.andExpect(jsonPath("$.status").value("Active")); // Verify status

		verify(containerService, times(1)).getContainerById("123");
	}

	@Test
	void testGetContainerById_NotFound() throws Exception {
		Mockito.when(containerService.getContainerById("999")).thenReturn(Optional.empty());

		mockMvc.perform(get("/api/containers/999"))
			.andExpect(status().isNotFound())
			.andExpect(status().reason("Container not found"));

		verify(containerService, times(1)).getContainerById("999");
	}

}
