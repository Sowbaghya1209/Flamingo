package ai.bzanalytics.logistics.flamingo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import ai.bzanalytics.logistics.flamingo.dto.BookingMasterDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDetailDTO;
import ai.bzanalytics.logistics.flamingo.security.JwtAuthenticationFilter;
import ai.bzanalytics.logistics.flamingo.service.BookingMasterService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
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
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class BookingMasterControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Mock
	private BookingMasterService bookingMasterService;

	@Mock
	private JwtAuthenticationFilter jwtFilter;

	@InjectMocks
	private BookingMasterController bookingMasterController;

	private ObjectMapper objectMapper;

	private BookingMasterDTO bookingMasterDTO;

	private ContainerDetailDTO containerDetailDTO;

	@BeforeEach
	public void setup() {
		containerDetailDTO = ContainerDetailDTO.builder().size("40ft").numberOfContainers(2).build();

		bookingMasterDTO = BookingMasterDTO.builder()
			.customer("John Doe")
			.bookingNo("BOOK123")
			.date(LocalDate.now())
			.instructions("Handle with care")
			.dischPort("NYC")
			.cargo("Electronics")
			.shipper("XYZ Corp.")
			.temperature("Ambient")
			.vessel("Ship ABC")
			.voyage("V123")
			.containerDetails(List.of(containerDetailDTO))
			.build();
		objectMapper = new ObjectMapper();

		objectMapper.registerModule(new JavaTimeModule());
		mockMvc = MockMvcBuilders.standaloneSetup(bookingMasterController).build();
		SecurityContextHolder.getContext()
			.setAuthentication(new UsernamePasswordAuthenticationToken("user", "", Collections.emptyList()));

	}

	@Test
	public void testCreateBookingMaster() throws Exception {
		when(bookingMasterService.saveBookingMaster(any(BookingMasterDTO.class)))
			.thenReturn("Booking master Saved successfully");

		mockMvc
			.perform(post("/api/bookings/save").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(bookingMasterDTO)))
			.andExpect(status().isOk())
			.andExpect(content().string("Booking master Saved successfully"));

		verify(bookingMasterService, times(1)).saveBookingMaster(any(BookingMasterDTO.class));
	}

	@Test
	public void testGetAllBookings() throws Exception {
		when(bookingMasterService.getAllBookings()).thenReturn(List.of(bookingMasterDTO));

		mockMvc.perform(get("/api/bookings"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$[0].bookingNo").value("BOOK123"));

		verify(bookingMasterService, times(1)).getAllBookings();
	}

	@Test
	public void testGetBookingById() throws Exception {
		when(bookingMasterService.getBookingById(1L)).thenReturn(bookingMasterDTO);

		mockMvc.perform(get("/api/bookings/1"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.bookingNo").value("BOOK123"));

		verify(bookingMasterService, times(1)).getBookingById(1L);
	}

	@Test
	public void testUpdateBooking() throws Exception {
		when(bookingMasterService.updateBooking(eq(1L), any(BookingMasterDTO.class))).thenReturn(bookingMasterDTO);

		mockMvc
			.perform(put("/api/bookings/1").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(bookingMasterDTO)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.bookingNo").value("BOOK123"));

		verify(bookingMasterService, times(1)).updateBooking(eq(1L), any(BookingMasterDTO.class));
	}

	@Test
	public void testDeleteBooking() throws Exception {
		doNothing().when(bookingMasterService).deleteBookingById(1L);

		mockMvc.perform(delete("/api/bookings/1")).andExpect(status().isOk());

		verify(bookingMasterService, times(1)).deleteBookingById(1L);
	}

	@Test
	public void testGetBookingByBookingNo() throws Exception {
		when(bookingMasterService.getBookingByBookingNo("BOOK123")).thenReturn(bookingMasterDTO);

		mockMvc.perform(get("/api/bookings/search").param("bookingNo", "BOOK123"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.bookingNo").value("BOOK123"));

		verify(bookingMasterService, times(1)).getBookingByBookingNo("BOOK123");
	}

}
