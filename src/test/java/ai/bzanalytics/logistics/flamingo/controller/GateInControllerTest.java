package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.BookingMasterDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateInDTO;
import ai.bzanalytics.logistics.flamingo.security.JwtAuthenticationFilter;
import ai.bzanalytics.logistics.flamingo.service.GateInService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class GateInControllerTest {

	private MockMvc mockMvc;

	@Mock
	private JwtAuthenticationFilter jwtFilter;

	@Mock
	private GateInService gateInService;

	@InjectMocks
	private GateInController gateInController;

	private ObjectMapper objectMapper;

	@BeforeEach
	public void setUp() {
		mockMvc = MockMvcBuilders.standaloneSetup(gateInController).build();
		SecurityContextHolder.getContext()
			.setAuthentication(new UsernamePasswordAuthenticationToken("user", "", Collections.emptyList()));
		objectMapper = new ObjectMapper();

		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
	}

	@Test
	public void testSaveGateIn() throws Exception {
		GateInDTO gateInDTO = new GateInDTO();
		gateInDTO.setVesselName("Vessel 123");
		gateInDTO.setVoyageNumber("V123");
		gateInDTO.setGateInDate(LocalDate.of(2025, 2, 10));
		gateInDTO.setBlDate(LocalDate.of(2025, 1, 10));
		gateInDTO.setTime(LocalTime.of(12, 0));

		gateInDTO.setBilling(BigDecimal.valueOf(1000));
		gateInDTO.setDppLimit(BigDecimal.valueOf(500));
		gateInDTO.setPrevOnHireDt(LocalDate.of(2025, 1, 1));

		mockMvc
			.perform(post("/api/gatein/add").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(gateInDTO)))
			.andExpect(status().isOk())
			.andExpect(content().string("GateIn saved successfully!"));
	}

}
