package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerStatusDTO;
import ai.bzanalytics.logistics.flamingo.model.ContainerStatus;

import java.util.List;
import java.util.Optional;

public interface ContainerStatusService {

	public void storeContainerStatus(String statuses);

	public List<ContainerStatusDTO> getAllContainerStatuses();

	public Optional<ContainerStatus> getContainerStatusById(Long id);

	public Object deleteContainerStatusById(Long id);

}
