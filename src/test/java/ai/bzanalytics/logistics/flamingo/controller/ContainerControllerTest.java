package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionMaterialsDTO;
import ai.bzanalytics.logistics.flamingo.dto.ConstructionSizeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerStatusDTO;
import ai.bzanalytics.logistics.flamingo.dto.TrailerMovementDTO;
import ai.bzanalytics.logistics.flamingo.service.ConstructionMaterialService;
import ai.bzanalytics.logistics.flamingo.service.ConstructionSizeService;
import ai.bzanalytics.logistics.flamingo.service.ContainerStatusService;
import ai.bzanalytics.logistics.flamingo.service.TrailerMovementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@ExtendWith(MockitoExtension.class)
public class ContainerControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Mock
	private TrailerMovementService trailerMovementService;

	@InjectMocks
	private ContainerController containerController;

	@Mock
	private ConstructionMaterialService constructionMaterialsService;

	@Mock
	private ContainerStatusService containerStatusService;

	@Mock
	private ConstructionSizeService constructionSizeService;

	private TrailerMovementDTO trailerMovementDTO;

	private ConstructionMaterialsDTO constructionMaterialsDTO;

	private ObjectMapper objectMapper;

	private ContainerStatusDTO containerStatusDTO;

	private ConstructionSizeDTO constructionSizeDTO;

	@BeforeEach
	public void setup() {
		objectMapper = new ObjectMapper();
		trailerMovementDTO = new TrailerMovementDTO(1L, "Load");

		mockMvc = MockMvcBuilders.standaloneSetup(containerController).build();

		SecurityContextHolder.getContext()
			.setAuthentication(new UsernamePasswordAuthenticationToken("user", "", Collections.emptyList()));

		constructionMaterialsDTO = new ConstructionMaterialsDTO();
		constructionMaterialsDTO.setId(1L);
		constructionMaterialsDTO.setConstructionMaterials("steel");

		containerStatusDTO = new ContainerStatusDTO();
		containerStatusDTO.setId(1L);
		containerStatusDTO.setContainerStatus("In Transit");

		constructionSizeDTO = new ConstructionSizeDTO();
		constructionSizeDTO.setId(1L);
		constructionSizeDTO.setConstructionSize("Large");
	}

	@Test
	public void testStoreTrailerMovementData_Success() throws Exception {
		doNothing().when(trailerMovementService).storeTrailerMovement(any());

		mockMvc
			.perform(post("/api/storeTrailerMovement").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(trailerMovementDTO)))
			.andExpect(status().isOk())
			.andExpect(content().string("Data stored successfully!"));
		verify(trailerMovementService, times(1)).storeTrailerMovement("Load");
	}

	@Test
	public void testStoreTrailerMovementData_Exception() throws Exception {
		TrailerMovementDTO trailerMovementDTO = new TrailerMovementDTO();
		trailerMovementDTO.setMovementType("MOVEMENT_TYPE");

		doThrow(new RuntimeException("Service error")).when(trailerMovementService).storeTrailerMovement(any());

		mockMvc
			.perform(post("/api/storeTrailerMovement").contentType(MediaType.APPLICATION_JSON)
				.content("{\"movementType\":\"MOVEMENT_TYPE\"}"))
			.andExpect(status().isOk())
			.andExpect(content().string("Error storing data: Service error"));

		verify(trailerMovementService, times(1)).storeTrailerMovement("MOVEMENT_TYPE");
	}

	@Test
	void testGetAllTrailerMovements() throws Exception {
		when(trailerMovementService.getAllTrailerMovements()).thenReturn(List.of(trailerMovementDTO));

		mockMvc.perform(get("/api/trailerMovements"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].movementType").value("Load"));
	}

	@Test
	void testDeleteTrailerMovement() throws Exception {
		when(trailerMovementService.deleteTrailerMovementById(1L)).thenReturn("Trailer movement deleted successfully");

		mockMvc.perform(delete("/api/trailerMovements/1"))
			.andExpect(status().isOk())
			.andExpect(content().string("Trailer movement deleted successfully"));
	}

	@Test
	void testStoreConstructionMaterialsData() throws Exception {
		doNothing().when(constructionMaterialsService).storeConstructionMaterials(any());

		mockMvc
			.perform(post("/api/storeConstructionMaterials").contentType(MediaType.APPLICATION_JSON)
				.content("{\"id\": 1, \"constructionMaterials\": \"Cement\"}"))
			.andExpect(status().isOk()) // Expect 200 OK status
			.andExpect(content().string("Data stored successfully!"));
	}

	@Test
	void testGetAllConstructionMaterials() throws Exception {
		when(constructionMaterialsService.getAllConstructionMaterials()).thenReturn(List.of(constructionMaterialsDTO));

		mockMvc.perform(get("/api/constructionMaterials"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].constructionMaterials").value("steel"));
	}

	@Test
	void testDeleteConstructionMaterial() throws Exception {
		when(constructionMaterialsService.deleteConstructionMaterialById(1L))
			.thenReturn("Construction material deleted successfully");

		mockMvc.perform(delete("/api/constructionMaterial/1"))
			.andExpect(status().isOk())
			.andExpect(content().string("Construction material deleted successfully"));
	}

	@Test
	void testDeleteConstructionMaterial_notFound() throws Exception {
		when(constructionMaterialsService.deleteConstructionMaterialById(99L))
			.thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction material not found!"));
		mockMvc.perform(delete("/api/constructionMaterial/99")).andExpect(status().isNotFound());
	}

	@Test
	void testStoreContainerStatusData() throws Exception {
		doNothing().when(containerStatusService).storeContainerStatus(any());

		mockMvc
			.perform(post("/api/storeContainerStatus").contentType(MediaType.APPLICATION_JSON)
				.content("{\"id\": 1, \"containerStatus\": \"In Transit\"}"))
			.andExpect(status().isOk()) // Expect 200 OK status
			.andExpect(content().string("Data stored successfully!"));
	}

	@Test
	void testGetAllContainerStatuses() throws Exception {
		when(containerStatusService.getAllContainerStatuses()).thenReturn(List.of(containerStatusDTO));

		mockMvc.perform(get("/api/containerStatuses"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].containerStatus").value("In Transit"));
	}

	@Test
	void testDeleteContainerStatus() throws Exception {
		when(containerStatusService.deleteContainerStatusById(1L)).thenReturn("Container status deleted successfully");

		mockMvc.perform(delete("/api/containerStatus/1"))
			.andExpect(status().isOk())
			.andExpect(content().string("Container status deleted successfully"));
	}

	@Test
	void testDeleteContainerStatus_notFound() throws Exception {
		when(containerStatusService.deleteContainerStatusById(99L))
			.thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "Container status not found!"));
		mockMvc.perform(delete("/api/containerStatus/99")).andExpect(status().isNotFound());

	}

	@Test
	void testStoreConstructionSizes() throws Exception {
		doNothing().when(constructionSizeService).saveConstructionSize(any());

		mockMvc
			.perform(post("/api/storeConstructionSizes").contentType(MediaType.APPLICATION_JSON)
				.content("{\"id\": 1, \"constructionSize\": \"Large\"}"))
			.andExpect(status().isOk()) // Expect 200 OK status
			.andExpect(content().string("Data stored successfully!"));
	}

	@Test
	void testGetAllConstructionSizes() throws Exception {
		when(constructionSizeService.getAllConstructionSizes()).thenReturn(List.of(constructionSizeDTO));

		mockMvc.perform(get("/api/constructionSizes"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].constructionSize").value("Large"));
	}

	@Test
	void testDeleteConstructionSize() throws Exception {
		when(constructionSizeService.deleteConstructionSizeById(1L))
			.thenReturn("Construction size deleted successfully");

		mockMvc.perform(delete("/api/constructionSize/1"))
			.andExpect(status().isOk())
			.andExpect(content().string("Construction size deleted successfully"));
	}

	@Test
	void testDeleteConstructionSize_notFound() throws Exception {
		when(constructionSizeService.deleteConstructionSizeById(99L))
			.thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction Size not found!"));

		mockMvc.perform(delete("/api/constructionSize/99")).andExpect(status().isNotFound());
	}

}
