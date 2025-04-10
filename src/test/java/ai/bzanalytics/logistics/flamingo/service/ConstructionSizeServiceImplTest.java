package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionSizeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.ConstructionSize;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.repo.BookingMasterRepository;
import ai.bzanalytics.logistics.flamingo.repo.ConstructionSizeRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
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
public class ConstructionSizeServiceImplTest {

	@Mock
	private ConstructionSizeRepository constructionSizeRepository;

	@Mock
	private ContainerRepository containerRepository;

	@Mock
	private ContainerService containerService;

	@InjectMocks
	private ConstructionSizeServiceImpl constructionSizeService;

	@Mock
	private BookingMasterRepository bookingMasterRepository;

	@Test
	public void testSaveConstructionSize_Success() {
		String size = "Large";

		constructionSizeService.saveConstructionSize(size);

		verify(constructionSizeRepository, times(1)).save(any(ConstructionSize.class));
	}

	@Test
	public void testSaveConstructionSize_Failure() {
		String size = "Large";

		doThrow(new RuntimeException("Failed to save")).when(constructionSizeRepository)
				.save(any(ConstructionSize.class));

		RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
			constructionSizeService.saveConstructionSize(size);
		});

		assertEquals("Failed to save construction size", thrown.getMessage());
	}

	@Test
	public void testGetAllConstructionSizes() {
		ConstructionSize size1 = new ConstructionSize();
		size1.setId(1L);
		size1.setSize("Small");

		ConstructionSize size2 = new ConstructionSize();
		size2.setId(2L);
		size2.setSize("Medium");

		when(constructionSizeRepository.findAll()).thenReturn(List.of(size1, size2));

		List<ConstructionSizeDTO> result = constructionSizeService.getAllConstructionSizes();

		assertEquals(2, result.size());
		assertEquals("Small", result.get(0).getConstructionSize());
		assertEquals("Medium", result.get(1).getConstructionSize());
	}

	@Test
	public void testGetConstructionSizeById_Found() {
		ConstructionSize constructionSize = new ConstructionSize();
		constructionSize.setId(1L);
		constructionSize.setSize("Large");

		when(constructionSizeRepository.findById(1L)).thenReturn(Optional.of(constructionSize));

		Optional<ConstructionSize> result = constructionSizeService.getConstructionSizeById(1L);
		assertTrue(result.isPresent());
		assertEquals("Large", result.get().getSize());
	}

	@Test
	public void testGetConstructionSizeById_NotFound() {

		when(constructionSizeRepository.findById(999L)).thenReturn(Optional.empty());

		Optional<ConstructionSize> result = constructionSizeService.getConstructionSizeById(999L);

		assertFalse(result.isPresent());
	}

	@Test
	public void testDeleteConstructionSizeById_ConstructionSizeFound_ContainersUsingSize() {
		ConstructionSize constructionSize = new ConstructionSize();
		constructionSize.setId(1L);
		constructionSize.setSize("Large");
		Container container = new Container();
		container.setContainerId("C123");

		container.setSize(constructionSize);

		List<Container> containers = new ArrayList<>();
		containers.add(container);
		String expectedErrorMessage = "Construction size is currently in use by the following container(s): "
				+ "C123";
		when(constructionSizeRepository.findById(1L)).thenReturn(Optional.of(constructionSize));
		when(containerRepository.findBySize(constructionSize)).thenReturn(containers);
		NotFoundException thrown = assertThrows(NotFoundException.class, () -> {
			constructionSizeService.deleteConstructionSizeById(1L);
		});

		assertEquals(expectedErrorMessage, thrown.getMessage());
	}




	@Test
	public void testDeleteConstructionSizeById_ConstructionSizeNotFound() {
		when(constructionSizeRepository.findById(999L)).thenReturn(Optional.empty());
		assertThrows(NotFoundException.class, () -> {
			constructionSizeService.deleteConstructionSizeById(999L);
		});

		verify(constructionSizeRepository, times(0)).deleteById(999L);
	}


	@Test
	public void testDeleteConstructionSizeById_NoContainersUsingSize() {
		ConstructionSize constructionSize = new ConstructionSize();
		constructionSize.setId(1L);
		constructionSize.setSize("Large");
		when(constructionSizeRepository.findById(1L)).thenReturn(Optional.of(constructionSize));
		when(containerRepository.findBySize(constructionSize)).thenReturn(new ArrayList<>());
		when(bookingMasterRepository.findAll()).thenReturn(new ArrayList<>());
		String result = (String) constructionSizeService.deleteConstructionSizeById(1L);
		assertEquals("Construction size deleted successfully!", result);
		verify(constructionSizeRepository, times(1)).deleteById(1L);
	}


}
