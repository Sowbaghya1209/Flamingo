package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.BookingMasterDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDetailDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.BookingMaster;
import ai.bzanalytics.logistics.flamingo.model.ConstructionSize;
import ai.bzanalytics.logistics.flamingo.model.ContainerDetail;
import ai.bzanalytics.logistics.flamingo.repo.BookingMasterRepository;
import ai.bzanalytics.logistics.flamingo.repo.ConstructionSizeRepository;
import ai.bzanalytics.logistics.flamingo.service.BookingMasterServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

class BookingMasterServiceImplTest {

	@InjectMocks
	private BookingMasterServiceImpl bookingMasterService;

	@Mock
	private BookingMasterRepository bookingMasterRepository;

	@Mock
	private ConstructionSizeRepository constructionSizeRepository;

	private BookingMasterDTO bookingMasterDTO;

	private ConstructionSize constructionSize;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		bookingMasterDTO = new BookingMasterDTO();
		bookingMasterDTO.setCustomer("Customer1");
		bookingMasterDTO.setBookingNo("BKG123");

	}

	@Test
	void testSaveBookingMaster_Success() {
		BookingMasterDTO bookingMasterDTO = new BookingMasterDTO();
		bookingMasterDTO.setBookingNo("BKG123");
		bookingMasterDTO.setCustomer("Customer1");
		bookingMasterDTO.setDate(LocalDate.now());
		bookingMasterDTO.setInstructions("Test Instructions");
		bookingMasterDTO.setDischPort("Test Port");
		bookingMasterDTO.setCargo("Test Cargo");
		bookingMasterDTO.setShipper("Test Shipper");
		bookingMasterDTO.setTemperature("25°C");
		bookingMasterDTO.setVessel("Test Vessel");
		bookingMasterDTO.setVoyage("Test Voyage");
		bookingMasterDTO.setContainerDetails(new ArrayList<>());

		ConstructionSize mockedSize = new ConstructionSize();
		mockedSize.setSize("40f");
		when(constructionSizeRepository.findBySize(anyString())).thenReturn(Optional.of(mockedSize));

		String result = bookingMasterService.saveBookingMaster(bookingMasterDTO);

		assert (result.equals("Booking master Saved successfully"));
		verify(bookingMasterRepository, times(1)).save(any(BookingMaster.class));
	}

	@Test
	void testDeleteBookingById_Success() {
		BookingMaster bookingMaster = new BookingMaster();
		bookingMaster.setId(1L);
		when(bookingMasterRepository.existsById(1L)).thenReturn(true);
		when(bookingMasterRepository.findById(1L)).thenReturn(Optional.of(bookingMaster));
		doNothing().when(bookingMasterRepository).deleteById(anyLong());
		String result = bookingMasterService.deleteBookingById(1L);
		verify(bookingMasterRepository, times(1)).deleteById(1L);
		assertEquals("Booking details deleted successfully!", result);
	}


	@Test
	void testGetBookingById_Success() {

		BookingMaster existingBookingMaster = new BookingMaster();
		existingBookingMaster.setBookingNo("BKG123");
		existingBookingMaster.setCustomer("Customer1");
		existingBookingMaster.setDate(LocalDate.now());
		existingBookingMaster.setInstructions("Test Instructions");
		existingBookingMaster.setDischPort("Test Port");
		existingBookingMaster.setCargo("Test Cargo");
		existingBookingMaster.setShipper("Test Shipper");
		existingBookingMaster.setTemperature("25°C");
		existingBookingMaster.setVessel("Test Vessel");
		existingBookingMaster.setVoyage("Test Voyage");
		existingBookingMaster.setContainerDetails(new ArrayList<>());
		when(bookingMasterRepository.findById(anyLong())).thenReturn(Optional.of(existingBookingMaster));

		BookingMasterDTO result = bookingMasterService.getBookingById(1L);

		assertNotNull(result);
		assertEquals("BKG123", result.getBookingNo());
		assertEquals("Customer1", result.getCustomer());
		assertEquals("Test Vessel", result.getVessel());
		assertEquals("Test Port", result.getDischPort());
		assert (result.getBookingNo().equals("BKG123"));
	}

	@Test
	void testGetBookingById_Failure() {

		when(bookingMasterRepository.findById(anyLong())).thenReturn(Optional.empty());

		try {
			bookingMasterService.getBookingById(1L);
		}
		catch (RuntimeException e) {
			assert (e.getMessage().contains("BookingMaster not found with id"));
		}
	}

	@Test
	void testGetAllBookings_Success() {
		BookingMaster booking1 = new BookingMaster();
		booking1.setBookingNo("BKG123");
		booking1.setCustomer("Customer1");
		booking1.setDate(LocalDate.now());
		booking1.setContainerDetails(new ArrayList<>());

		BookingMaster booking2 = new BookingMaster();
		booking2.setBookingNo("BKG124");
		booking2.setCustomer("Customer2");
		booking2.setDate(LocalDate.now());
		booking2.setContainerDetails(new ArrayList<>());

		List<BookingMaster> bookingMasters = Arrays.asList(booking1, booking2);

		when(bookingMasterRepository.findAll()).thenReturn(bookingMasters);

		List<BookingMasterDTO> result = bookingMasterService.getAllBookings();

		assertNotNull(result);
		assertEquals(2, result.size());
		assertEquals("BKG123", result.get(0).getBookingNo());
		assertEquals("Customer1", result.get(0).getCustomer());
		assertEquals("BKG124", result.get(1).getBookingNo());
		assertEquals("Customer2", result.get(1).getCustomer());
		verify(bookingMasterRepository, times(1)).findAll();
	}

	@Test
	void testUpdateBooking_Success() {
		BookingMasterDTO updatedBookingDTO = new BookingMasterDTO();
		updatedBookingDTO.setBookingNo("BKG124");

		BookingMaster existingBookingMaster = new BookingMaster();
		existingBookingMaster.setBookingNo("BKG123");

		ContainerDetailDTO containerDetailDTO = new ContainerDetailDTO("40f", 2);
		updatedBookingDTO.setContainerDetails(Collections.singletonList(containerDetailDTO));

		ConstructionSize mockedSize = new ConstructionSize();
		mockedSize.setSize("40f");
		when(constructionSizeRepository.findBySize(anyString())).thenReturn(Optional.of(mockedSize));

		BookingMaster existingBooking = new BookingMaster();
		existingBooking.setBookingNo("BKG123");
		existingBooking.setCustomer("Existing Customer");
		existingBooking.setDate(LocalDate.now().minusDays(1));

		when(bookingMasterRepository.findById(anyLong())).thenReturn(Optional.of(existingBookingMaster));
		when(bookingMasterRepository.save(any(BookingMaster.class))).thenReturn(existingBookingMaster);

		BookingMasterDTO result = bookingMasterService.updateBooking(1L, updatedBookingDTO);

		assert (result != null);
		assert (result.getBookingNo().equals("BKG124"));
		verify(bookingMasterRepository, times(1)).save(any(BookingMaster.class));
	}

	@Test
	void testUpdateBooking_Failure_BookingNotFound() {
		BookingMasterDTO updatedBookingDTO = new BookingMasterDTO();
		updatedBookingDTO.setBookingNo("BKG124");

		when(bookingMasterRepository.findById(anyLong())).thenReturn(Optional.empty());

		try {
			bookingMasterService.updateBooking(1L, updatedBookingDTO);
		}
		catch (RuntimeException e) {
			assert (e.getMessage().contains("BookingMaster not found with id"));
		}
	}

	@Test
	void testGetBookingByBookingNo_Success() {
		ConstructionSize mockedSize = new ConstructionSize();
		mockedSize.setSize("40f");
		BookingMaster bookingMaster = new BookingMaster();
		bookingMaster.setBookingNo("BKG123");
		ContainerDetail containerDetail = new ContainerDetail(1L, mockedSize, 2);
		bookingMaster.setContainerDetails(List.of(containerDetail));
		when(bookingMasterRepository.findByBookingIdLikeSubstring("BKG123")).thenReturn(List.of(bookingMaster));

		List<BookingMasterDTO> result = bookingMasterService.searchBookingByBookingNo("BKG123");

		assertNotNull(result, "The result list should not be null.");
		assertFalse(result.isEmpty(), "The result list should not be empty.");

		BookingMasterDTO resultBooking = result.get(0);
		assertEquals("BKG123", resultBooking.getBookingNo(), "The booking number should match.");

		assertNotNull(resultBooking.getContainerDetails(), "Container details should not be null.");
		assertEquals(1, resultBooking.getContainerDetails().size(), "Container details size should be 1.");
		assertEquals("40f", resultBooking.getContainerDetails().get(0).getSize(), "The container size should match.");
	}
	@Test
	void testGetBookingByBookingNo_Failure() {
		when(bookingMasterRepository.findByBookingIdLikeSubstring("BKG123")).thenReturn(List.of());
		NotFoundException exception = assertThrows(NotFoundException.class, () -> {
			bookingMasterService.searchBookingByBookingNo("BKG123");
		});

		assertTrue(exception.getMessage().contains("No bookings found matching the search criteria."),
				"The exception message should contain 'No bookings found matching the search criteria.'");
	}

	@Test
	void testConvertToEntity_Success() {
		ContainerDetailDTO detailsDto = new ContainerDetailDTO("40f", 2);
		BookingMasterDTO dto = new BookingMasterDTO();
		dto.setBookingNo("BKG123");
		dto.setContainerDetails(List.of(detailsDto));
		ConstructionSize mockedSize = new ConstructionSize();
		mockedSize.setSize("40f");
		when(constructionSizeRepository.findBySize(anyString())).thenReturn(Optional.of(mockedSize));
		BookingMaster result = bookingMasterService.convertToEntity(dto);

		assert (result != null);
		assert (result.getBookingNo().equals("BKG123"));
	}

}
