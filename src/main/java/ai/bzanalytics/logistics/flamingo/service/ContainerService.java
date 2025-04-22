package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerMovementDto;
import ai.bzanalytics.logistics.flamingo.model.Container;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ContainerService {

	public String addContainer(ContainerDTO containerDTO);

	public List<ContainerDTO> getAllContainers();

	public Optional<ContainerDTO> getContainerById(Long id);

	public ContainerDTO mapToContainerDTO(Container container);

	public Container mapToContainer(ContainerDTO containerDTO);

	public void deleteContainer(Long containerId);

	public String updateContainer(Long containerId, ContainerDTO containerDTO);
	public List<ContainerDTO> searchContainersById(String searchQuery);
	public Map<String, Object> getContainerStats();
	public List<ContainerMovementDto> getContainerMovements();

}