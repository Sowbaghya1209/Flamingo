package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.BookingMasterDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDetailDTO;
import ai.bzanalytics.logistics.flamingo.model.BookingMaster;
import ai.bzanalytics.logistics.flamingo.model.ConstructionSize;
import ai.bzanalytics.logistics.flamingo.model.ContainerDetail;
import ai.bzanalytics.logistics.flamingo.repo.BookingMasterRepository;
import ai.bzanalytics.logistics.flamingo.repo.ConstructionSizeRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerDetailsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingMasterServiceImpl implements BookingMasterService {

	private BookingMasterRepository bookingMasterRepository;

	private ContainerDetailsRepository containerDetailsRepository;

	private ConstructionSizeRepository constructionSizeRepository;

	@Override
	public String saveBookingMaster(BookingMasterDTO bookingMasterDTO) {
		// Convert DTO to Entity
		BookingMaster bookingMaster = convertToEntity(bookingMasterDTO);

		bookingMasterRepository.save(bookingMaster);
		return "Booking master Saved successfully";
	}

	public void deleteBookingById(Long id) {
		bookingMasterRepository.deleteById(id);
	}

	private BookingMaster convertToEntity(BookingMasterDTO bookingMasterDTO) {
		// Create a new BookingMaster entity
		BookingMaster bookingMaster = new BookingMaster();
		bookingMaster.setCustomer(bookingMasterDTO.getCustomer());
		bookingMaster.setBookingNo(bookingMasterDTO.getBookingNo());
		bookingMaster.setDate(bookingMasterDTO.getDate());
		bookingMaster.setInstructions(bookingMasterDTO.getInstructions());
		bookingMaster.setDischPort(bookingMasterDTO.getDischPort());
		bookingMaster.setCargo(bookingMasterDTO.getCargo());
		bookingMaster.setShipper(bookingMasterDTO.getShipper());
		bookingMaster.setTemperature(bookingMasterDTO.getTemperature());
		bookingMaster.setVessel(bookingMasterDTO.getVessel());
		bookingMaster.setVoyage(bookingMasterDTO.getVoyage());

		// Convert the container details list from DTO to entities
		List<ContainerDetail> containerDetailsList = new ArrayList<>();
		for (ContainerDetailDTO containerDetailsDTO : bookingMasterDTO.getContainerDetails()) {
			ContainerDetail containerDetails = new ContainerDetail();
			containerDetails.setNumberOfContainers(containerDetailsDTO.getNumberOfContainers());
			ConstructionSize size = constructionSizeRepository.findBySize(containerDetailsDTO.getSize())
				.orElseThrow(() -> new RuntimeException("Construction not available"));
			containerDetails.setConstructionSize(size);
			containerDetailsList.add(containerDetails);
		}
		bookingMaster.setContainerDetails(containerDetailsList);

		return bookingMaster;
	}

	private BookingMasterDTO convertToDto(BookingMaster bookingMaster) {
		BookingMasterDTO dto = new BookingMasterDTO();
		dto.setCustomer(bookingMaster.getCustomer());
		dto.setBookingNo(bookingMaster.getBookingNo());
		dto.setDate(bookingMaster.getDate());
		dto.setInstructions(bookingMaster.getInstructions());
		dto.setDischPort(bookingMaster.getDischPort());
		dto.setCargo(bookingMaster.getCargo());
		dto.setShipper(bookingMaster.getShipper());
		dto.setTemperature(bookingMaster.getTemperature());
		dto.setVessel(bookingMaster.getVessel());
		dto.setVoyage(bookingMaster.getVoyage());
		// Convert ContainerDetails list
		List<ContainerDetailDTO> containerDetailDTOs = bookingMaster.getContainerDetails()
			.stream()
			.map(containerDetail -> {
				ContainerDetailDTO containerDetailDTO = new ContainerDetailDTO();
				containerDetailDTO.setNumberOfContainers(containerDetail.getNumberOfContainers());
				containerDetailDTO.setSize(containerDetail.getConstructionSize().getSize());
				return containerDetailDTO;
			})
			.collect(Collectors.toList());
		dto.setContainerDetails(containerDetailDTOs);
		return dto;
	}

	public BookingMasterDTO updateBooking(Long id, BookingMasterDTO bookingMasterDTO) {
		Optional<BookingMaster> existingBookingMasterOptional = bookingMasterRepository.findById(id);
		if (existingBookingMasterOptional.isPresent()) {
			BookingMaster existingBookingMaster = existingBookingMasterOptional.get();
			// Update fields
			existingBookingMaster.setCustomer(bookingMasterDTO.getCustomer());
			existingBookingMaster.setBookingNo(bookingMasterDTO.getBookingNo());
			existingBookingMaster.setDate(bookingMasterDTO.getDate());
			existingBookingMaster.setInstructions(bookingMasterDTO.getInstructions());
			existingBookingMaster.setDischPort(bookingMasterDTO.getDischPort());
			existingBookingMaster.setCargo(bookingMasterDTO.getCargo());
			existingBookingMaster.setShipper(bookingMasterDTO.getShipper());
			existingBookingMaster.setTemperature(bookingMasterDTO.getTemperature());
			existingBookingMaster.setVessel(bookingMasterDTO.getVessel());
			existingBookingMaster.setVoyage(bookingMasterDTO.getVoyage());

			// Update container details
			List<ContainerDetail> updatedContainerDetails = bookingMasterDTO.getContainerDetails()
				.stream()
				.map(containerDetailDTO -> {
					ContainerDetail containerDetail = new ContainerDetail();
					containerDetail.setNumberOfContainers(containerDetailDTO.getNumberOfContainers());
					ConstructionSize size = constructionSizeRepository.findBySize(containerDetailDTO.getSize())
						.orElseThrow(() -> new RuntimeException("Construction size not available"));
					containerDetail.setConstructionSize(size);
					return containerDetail;
				})
				.collect(Collectors.toList());
			existingBookingMaster.setContainerDetails(updatedContainerDetails);

			// Save updated entity
			BookingMaster updatedBookingMaster = bookingMasterRepository.save(existingBookingMaster);
			return convertToDto(updatedBookingMaster);
		}
		else {
			try {
				throw new Exception("BookingMaster not found with id: " + id);
			}
			catch (Exception e) {
				throw new RuntimeException(e);
			}
		}
	}

	public List<BookingMasterDTO> getAllBookings() {
		List<BookingMaster> bookingMasters = bookingMasterRepository.findAll();
		return bookingMasters.stream().map(this::convertToDto).collect(Collectors.toList());
	}

	public BookingMasterDTO getBookingById(Long id) {
		return bookingMasterRepository.findById(id)
			.map(this::convertToDto)
			.orElseThrow(() -> new RuntimeException("BookingMaster not found with id: " + id));
	}

	public BookingMasterDTO getBookingByBookingNo(String bookingNo) {
		BookingMaster bookingMaster = bookingMasterRepository.findByBookingNo(bookingNo)
			.orElseThrow(() -> new RuntimeException("BookingMaster not found with bookingNo: " + bookingNo));
		return convertToDto(bookingMaster);
	}

}