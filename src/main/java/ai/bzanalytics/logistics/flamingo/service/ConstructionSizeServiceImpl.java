package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionSizeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.*;
import ai.bzanalytics.logistics.flamingo.repo.BookingMasterRepository;
import ai.bzanalytics.logistics.flamingo.repo.ConstructionSizeRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConstructionSizeServiceImpl implements ConstructionSizeService {

	private final ConstructionSizeRepository constructionSizeRepository;

	private final ContainerRepository containerRepository;
	private final BookingMasterRepository bookingMasterRepository;

	private final ContainerService containerService;

	public void saveConstructionSize(String sizes) {
		try {
			ConstructionSize constructionSize = ConstructionSize.builder().size(sizes).build();
			constructionSizeRepository.save(constructionSize);
		} catch (Exception e) {
			System.err.println("Error saving construction size: " + e.getMessage());
			throw new RuntimeException("Failed to save construction size", e);
		}
	}

	public List<ConstructionSizeDTO> getAllConstructionSizes() {

		List<ConstructionSize> constructionSizes = constructionSizeRepository.findAll();

		return constructionSizes.stream()
				.map(constructionSize -> new ConstructionSizeDTO(constructionSize.getId(), constructionSize.getSize()))
				.collect(Collectors.toList());
	}

	// Get a specific construction size by ID
	public Optional<ConstructionSize> getConstructionSizeById(Long id) {
		return constructionSizeRepository.findById(id);
	}

	public Object deleteConstructionSizeById(Long id) {

		// Check if the construction size exists
		Optional<ConstructionSize> constructionSize = constructionSizeRepository.findById(id);
		if (constructionSize.isPresent()) {
			ConstructionSize size = constructionSize.get();
			List<Container> constructionSizeList = containerRepository.findBySize(constructionSize.get());
			if (!constructionSizeList.isEmpty()) {
				List<String> containerIds = constructionSizeList.stream()
						.map(Container::getContainerId)
						.toList();
				String errorMessage = "Construction size is currently in use by the following container(s): "
						+ containerIds.stream()
						.map(String::valueOf)
						.collect(Collectors.joining(", "));
				throw new NotFoundException(errorMessage);

				}
			List<BookingMaster> bookings = bookingMasterRepository.findAll();
			List<Long> bookingIdsUsingSize = bookings.stream()
					.filter(booking -> booking.getContainerDetails().stream()
							.anyMatch(detail -> {
								ConstructionSize detailSize = detail.getConstructionSize();
								return detailSize != null && detailSize.getId().equals(size.getId());
							}))
					.map(BookingMaster::getId)
					.toList();
			if (!bookingIdsUsingSize.isEmpty()) {
				String errorMessage = "Construction size is in use by booking(s): "
						+ bookingIdsUsingSize.stream().map(String::valueOf).collect(Collectors.joining(", "));
				throw new NotFoundException(errorMessage);
			}
				constructionSizeRepository.deleteById(id);
				return "Construction size deleted successfully!";

			}
			throw new NotFoundException("Construction size not found!");
		}

	}


