package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.BookingMasterDTO;
import ai.bzanalytics.logistics.flamingo.model.BookingMaster;

import java.util.List;

public interface BookingMasterService {

	public String saveBookingMaster(BookingMasterDTO bookingMasterDto);

	public BookingMasterDTO getBookingById(Long id);

	public List<BookingMasterDTO> getAllBookings();

	public BookingMasterDTO updateBooking(Long id, BookingMasterDTO bookingMasterDTO);

	public void deleteBookingById(Long id);

	public BookingMasterDTO getBookingByBookingNo(String bookingNo);

}