package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.BookingMasterDTO;
import ai.bzanalytics.logistics.flamingo.service.BookingMasterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "BookingMaster-v1", description = "Operations related to booking masters")
@RestController
@RequestMapping("/api/V1/bookings")
@RequiredArgsConstructor
@CrossOrigin
public class BookingMasterController {

	private final BookingMasterService bookingMasterService;

	@PostMapping("/save")
	@Operation(
			summary = "Create a new Booking Master",
			description = "Save a new booking master in the system."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "Booking Master created successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String createBookingMaster(@RequestBody BookingMasterDTO bookingMasterDTO) {
		try {
			return bookingMasterService.saveBookingMaster(bookingMasterDTO);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error Creating Booking: " + e.getMessage(), e);
		}
	}

	@GetMapping
	@Operation(
			summary = "Get All Bookings",
			description = "Fetch all booking masters from the system."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "List of all bookings retrieved successfully",
			content = @Content(schema = @Schema(implementation = BookingMasterDTO.class))
	)
	public List<BookingMasterDTO> getAllBookings() {
		try {
			return bookingMasterService.getAllBookings();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving bookings: " + e.getMessage(), e);
		}
	}

	@GetMapping("/{id}")
	@Operation(
			summary = "Get Booking by ID",
			description = "Fetch the details of a specific booking master based on its ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Booking retrieved successfully",
			content = @Content(schema = @Schema(implementation = BookingMasterDTO.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "Booking not found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public BookingMasterDTO getBookingById(@PathVariable Long id) {
		try {
			return bookingMasterService.getBookingById(id);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving booking: " + e.getMessage(), e);
		}
	}

	@PutMapping("/{id}")
	@Operation(
			summary = "Update Booking Master",
			description = "Update the details of a specific booking master."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Booking Master updated successfully",
			content = @Content(schema = @Schema(implementation = BookingMasterDTO.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "Booking not found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public BookingMasterDTO updateBooking(@PathVariable Long id, @RequestBody BookingMasterDTO bookingMasterDTO) {
		try {
			return bookingMasterService.updateBooking(id, bookingMasterDTO);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error updating booking: " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/{id}")
	@Operation(
			summary = "Delete Booking Master",
			description = "Delete a specific booking master based on its ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "204",
			description = "Booking Master deleted successfully"
	)
	public String deleteBooking(@PathVariable Long id) {
		try {
			return bookingMasterService.deleteBookingById(id);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error deleting booking: " + e.getMessage(), e);
		}
	}

	@GetMapping("/search")
	@Operation(
			summary = "Search Booking by Booking Number",
			description = "Fetch the details of a booking master using the booking number."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Booking found successfully",
			content = @Content(schema = @Schema(implementation = BookingMasterDTO.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "Booking not found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public List<BookingMasterDTO> getBookingByBookingNo(@RequestParam String bookingNo) {
		try {
			return bookingMasterService.searchBookingByBookingNo(bookingNo);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving booking: " + e.getMessage(), e);
		}
	}
}
