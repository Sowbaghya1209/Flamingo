package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.BookingMasterDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.model.BookingMaster;
import ai.bzanalytics.logistics.flamingo.service.BookingMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingMasterController {

	@Autowired
	private BookingMasterService bookingMasterService;

	@PostMapping("/save")
	public String createBookingMaster(@RequestBody BookingMasterDTO bookingMasterDTO) {

		return bookingMasterService.saveBookingMaster(bookingMasterDTO);
	}

	// Retrieve all bookings
	@GetMapping
	public List<BookingMasterDTO> getAllBookings() {
		return bookingMasterService.getAllBookings();
	}

	// Retrieve a booking by ID
	@GetMapping("/{id}")
	public BookingMasterDTO getBookingById(@PathVariable Long id) {
		return bookingMasterService.getBookingById(id);
	}

	// Update an existing booking
	@PutMapping("/{id}")
	public BookingMasterDTO updateBooking(@PathVariable Long id, @RequestBody BookingMasterDTO bookingMasterDTO) {
		return bookingMasterService.updateBooking(id, bookingMasterDTO);
	}

	// Delete a booking
	@DeleteMapping("/{id}")
	public void deleteBooking(@PathVariable Long id) {
		bookingMasterService.deleteBookingById(id);
	}

	@GetMapping("/search")
	public BookingMasterDTO getBookingByBookingNo(@RequestParam String bookingNo) {
		return bookingMasterService.getBookingByBookingNo(bookingNo);
	}

}