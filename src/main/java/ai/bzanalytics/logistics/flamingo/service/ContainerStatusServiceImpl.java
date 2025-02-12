package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerStatusDTO;
import ai.bzanalytics.logistics.flamingo.model.ConstructionSize;
import ai.bzanalytics.logistics.flamingo.model.ContainerStatus;
import ai.bzanalytics.logistics.flamingo.repo.ContainerStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContainerStatusServiceImpl implements ContainerStatusService {

	private ContainerStatusRepository containerStatusRepository;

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

	public String deleteContainerStatusById(Long id) {
		if (!containerStatusRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Container status not found!");
		}
		containerStatusRepository.deleteById(id);
		return "Container status deleted successfully!";

	}

}
