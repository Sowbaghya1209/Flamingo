package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDamageTypeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerGradeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerMoveTypeDTO;
import ai.bzanalytics.logistics.flamingo.service.ContainerSettingsService;
import com.fasterxml.jackson.databind.ObjectMapper;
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

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class ContainerSettingsControllerTest {

	private MockMvc mockMvc;

	@Mock
	private ContainerSettingsService containerService;

	private ContainerGradeDTO containerGradeDTO;

	@InjectMocks
	private ContainerSettingsController containerSettingsController;

	private ObjectMapper objectMapper;

	private ContainerDamageTypeDTO containerDamageTypeDTO;

	private ContainerMoveTypeDTO containerMoveTypeDTO;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.standaloneSetup(containerSettingsController).build();
		SecurityContextHolder.getContext()
			.setAuthentication(new UsernamePasswordAuthenticationToken("user", "", Collections.emptyList()));
		objectMapper = new ObjectMapper();

		containerGradeDTO = new ContainerGradeDTO();
		containerGradeDTO.setId(1L);
		containerGradeDTO.setContainerGrade("Grade A");

		containerDamageTypeDTO = new ContainerDamageTypeDTO();
		containerDamageTypeDTO.setId(1L);
		containerDamageTypeDTO.setDamageType("Crack");

		containerMoveTypeDTO = new ContainerMoveTypeDTO();
		containerMoveTypeDTO.setId(1L);
		containerMoveTypeDTO.setMoveType("Lift");
	}

	@Test
	void testGetAllContainerGrades() throws Exception {
		when(containerService.getAllContainerGrades()).thenReturn(List.of(containerGradeDTO));

		mockMvc.perform(get("/api/container/setting/grades"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].containerGrade").value("Grade A"));
	}

	@Test
	void testSaveContainerGrade() throws Exception {
		when(containerService.saveContainerGrade(containerGradeDTO)).thenReturn("Grade saved successfully");

		mockMvc
			.perform(post("/api/container/setting/grades").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(containerGradeDTO)))
			.andExpect(status().isOk())
			.andExpect(content().string("Grade saved successfully"));
	}

	@Test
	void testDeleteContainerGrade() throws Exception {

		when(containerService.deleteContainerGradeById(1L)).thenReturn("Grade deleted successfully");

		mockMvc.perform(delete("/api/container/setting/grades/1"))
			.andExpect(status().isOk())
			.andExpect(content().string("Grade deleted successfully"));
	}

	@Test
	void testGetAllContainerDamageTypes() throws Exception {
		when(containerService.getAllContainerDamageTypes()).thenReturn(List.of(containerDamageTypeDTO));

		mockMvc.perform(get("/api/container/setting/damage-types"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].damageType").value("Crack"));
	}

	@Test
	void testSaveContainerDamageType() throws Exception {
		when(containerService.saveContainerDamageType(containerDamageTypeDTO))
			.thenReturn("Damage type saved successfully");

		mockMvc
			.perform(post("/api/container/setting/damage-types").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(containerDamageTypeDTO)))
			.andExpect(status().isOk())
			.andExpect(content().string("Damage type saved successfully"));
	}

	@Test
	void testDeleteContainerDamageType() throws Exception {
		when(containerService.deleteContainerDamageTypeById(1L)).thenReturn("Damage type deleted successfully");

		mockMvc.perform(delete("/api/container/setting/damage-types/1"))
			.andExpect(status().isOk())
			.andExpect(content().string("Damage type deleted successfully"));
	}

	@Test
	void testGetAllContainerMoveTypes() throws Exception {
		when(containerService.getAllContainerMoveTypes()).thenReturn(List.of(containerMoveTypeDTO));

		mockMvc.perform(get("/api/container/setting/move-types"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].moveType").value("Lift"));
	}

	@Test
	void testSaveContainerMoveType() throws Exception {
		when(containerService.saveContainerMoveType(containerMoveTypeDTO)).thenReturn("Move type saved successfully");

		mockMvc
			.perform(post("/api/container/setting/move-types").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(containerMoveTypeDTO)))
			.andExpect(status().isOk())
			.andExpect(content().string("Move type saved successfully"));
	}

	@Test
	void testDeleteContainerMoveType() throws Exception {
		when(containerService.deleteContainerMoveTypeById(1L)).thenReturn("Move type deleted successfully");

		mockMvc.perform(delete("/api/container/setting/move-types/1"))
			.andExpect(status().isOk())
			.andExpect(content().string("Move type deleted successfully"));
	}

}
