package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.BookingMasterDTO;
import ai.bzanalytics.logistics.flamingo.model.BookingMaster;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingMasterService {

	public String saveBookingMaster(BookingMasterDTO bookingMasterDto);

	public BookingMasterDTO getBookingById(Long id);

	public List<BookingMasterDTO> getAllBookings();

	public BookingMasterDTO updateBooking(Long id, BookingMasterDTO bookingMasterDTO);

	public String deleteBookingById(Long id);

	public List<BookingMasterDTO> searchBookingByBookingNo(String bookingNo);

}