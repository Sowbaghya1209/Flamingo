package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerStatusDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.ContainerStatus;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerStatusRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ContainerStatusServiceImplTest {

	@Mock
	private ContainerStatusRepository containerStatusRepository;

	@Mock
	private ContainerRepository containerRepository;

	@Mock
	private ContainerService containerService;

	@InjectMocks
	private ContainerStatusServiceImpl containerStatusService;

	@Test
	public void testStoreContainerStatus_Success() {

		String status = "Active";

		containerStatusService.storeContainerStatus(status);

		verify(containerStatusRepository, times(1)).save(any(ContainerStatus.class));
	}

	@Test
	public void testStoreContainerStatus_Failure() {
		String status = "Active";

		doThrow(new RuntimeException("Failed to save")).when(containerStatusRepository)
			.save(any(ContainerStatus.class));

		RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
			containerStatusService.storeContainerStatus(status);
		});

		assertEquals("Failed to save construction statuses", thrown.getMessage());
	}

	@Test
	public void testGetAllContainerStatuses() {
		ContainerStatus containerStatus1 = new ContainerStatus();
		containerStatus1.setId(1L);
		containerStatus1.setStatus("Active");

		ContainerStatus containerStatus2 = new ContainerStatus();
		containerStatus2.setId(2L);
		containerStatus2.setStatus("Inactive");

		when(containerStatusRepository.findAll()).thenReturn(List.of(containerStatus1, containerStatus2));

		List<ContainerStatusDTO> result = containerStatusService.getAllContainerStatuses();

		assertEquals(2, result.size());
		assertEquals("Active", result.get(0).getContainerStatus());
		assertEquals("Inactive", result.get(1).getContainerStatus());
	}

	@Test
	public void testGetContainerStatusById_Found() {
		ContainerStatus containerStatus = new ContainerStatus();
		containerStatus.setId(1L);
		containerStatus.setStatus("Active");

		when(containerStatusRepository.findById(1L)).thenReturn(Optional.of(containerStatus));

		Optional<ContainerStatus> result = containerStatusService.getContainerStatusById(1L);

		assertTrue(result.isPresent());
		assertEquals("Active", result.get().getStatus());
	}

	@Test
	public void testGetContainerStatusById_NotFound() {
		when(containerStatusRepository.findById(999L)).thenReturn(Optional.empty());
		Optional<ContainerStatus> result = containerStatusService.getContainerStatusById(999L);

		assertFalse(result.isPresent());
	}


	@Test
	public void testDeleteContainerStatusById_ContainerStatusFound_ContainersUsingStatus() {
		ContainerStatus containerStatus = new ContainerStatus();
		containerStatus.setId(1L);
		containerStatus.setStatus("Active");
		Container container1 = new Container();
		container1.setContainerId("C123");

		Container container2 = new Container();
		container2.setContainerId("C456");

		List<Container> containers = List.of(container1, container2);
		List<String> containerIds = containers.stream()
				.map(Container::getContainerId)
				.collect(Collectors.toList());
		String expectedErrorMessage = "Container status is currently in use by the following container(s): "
				+ String.join(", ", containerIds);
		when(containerStatusRepository.existsById(1L)).thenReturn(true);
		when(containerStatusRepository.findById(1L)).thenReturn(Optional.of(containerStatus));
		when(containerRepository.findByStatus(containerStatus)).thenReturn(containers);
		NotFoundException thrown = assertThrows(NotFoundException.class, () -> {
			containerStatusService.deleteContainerStatusById(1L);
		});

		assertEquals(expectedErrorMessage, thrown.getMessage());
	}


	@Test
	public void testDeleteContainerStatusById_ContainerStatusNotFound() {
		when(containerStatusRepository.existsById(999L)).thenReturn(false);

		assertThrows(NotFoundException.class, () -> {
			containerStatusService.deleteContainerStatusById(999L);
		});

	}

	@Test
	public void testDeleteContainerStatusById_NoContainersUsingStatus() {
		ContainerStatus containerStatus = new ContainerStatus();
		containerStatus.setId(1L);
		containerStatus.setStatus("Active");

		when(containerStatusRepository.existsById(1L)).thenReturn(true);
		when(containerStatusRepository.findById(1L)).thenReturn(Optional.of(containerStatus));
		when(containerRepository.findByStatus(containerStatus)).thenReturn(new ArrayList<>());

		String result = (String) containerStatusService.deleteContainerStatusById(1L);

		assertEquals("Container status deleted successfully!", result);
	}

}
