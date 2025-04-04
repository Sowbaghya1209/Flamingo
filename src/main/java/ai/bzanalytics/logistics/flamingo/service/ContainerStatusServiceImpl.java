package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerStatusDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.ContainerStatus;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContainerStatusServiceImpl implements ContainerStatusService {

	private final ContainerStatusRepository containerStatusRepository;

	private final ContainerRepository containerRepository;

	private final ContainerService containerService;

	public void storeContainerStatus(String statuses) {
		try {
			ContainerStatus containerStatus = ContainerStatus.builder().status(statuses).build();
			containerStatusRepository.save(containerStatus);
		}
		catch (Exception e) {
			System.err.println("Error saving construction statuses: " + e.getMessage());
			throw new RuntimeException("Failed to save construction statuses", e);
		}
	}

	public List<ContainerStatusDTO> getAllContainerStatuses() {
		List<ContainerStatus> containerStatuses = containerStatusRepository.findAll();
		return containerStatuses.stream()
			.map(containerStatus -> new ContainerStatusDTO(containerStatus.getId(), containerStatus.getStatus()))
			.collect(Collectors.toList());
	}

	// Get a specific container status by ID
	public Optional<ContainerStatus> getContainerStatusById(Long id) {
		return containerStatusRepository.findById(id);
	}

	public Object deleteContainerStatusById(Long id) {
		if (containerStatusRepository.existsById(id)) {
			ContainerStatus status = containerStatusRepository.findById(id)
					.orElseThrow(() -> new RuntimeException("Container status not found"));
			List<Container> containersUsingStatus = containerRepository.findByStatus(status);
			if (!containersUsingStatus.isEmpty()) {
				List<String> containerIds = containersUsingStatus.stream()
						.map(Container::getContainerId)
						.collect(Collectors.toList());
				String errorMessage = "Container status is currently in use by the following container(s): "
						+ containerIds.stream()
						.map(String::valueOf)
						.collect(Collectors.joining(", "));
				throw new NotFoundException(errorMessage);
			}

			containerStatusRepository.deleteById(id);
			return "Container status deleted successfully!";
		}

		throw new NotFoundException("Container status not found!");
	}

}
