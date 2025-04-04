package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionMaterialsDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.ConstructionMaterials;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.repo.ConstructionMaterialRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
import ai.bzanalytics.logistics.flamingo.service.ConstructionMaterialServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class ConstructionMaterialServiceImplTest {

	@InjectMocks
	private ConstructionMaterialServiceImpl constructionMaterialService;

	@Mock
	private ConstructionMaterialRepository constructionMaterialRepository;

	@Mock
	private ContainerRepository containerRepository;

	@Mock
	private ContainerService containerService;

	private ConstructionMaterials constructionMaterial;

	private Container container;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);

		constructionMaterial = new ConstructionMaterials();
		constructionMaterial.setId(1L);
		constructionMaterial.setMaterial("Steel");

		container = new Container();
		container.setContainerId("C123");
		container.setConstructionMaterial(constructionMaterial);
	}

	@Test
	public void testStoreConstructionMaterials_Success() {
		String material = "Steel";

		constructionMaterialService.storeConstructionMaterials(material);
		verify(constructionMaterialRepository, times(1)).save(any(ConstructionMaterials.class));
	}

	@Test
	public void testGetAllConstructionMaterials_Success() {
		List<ConstructionMaterials> materials = new ArrayList<>();
		materials.add(constructionMaterial);
		when(constructionMaterialRepository.findAll()).thenReturn(materials);

		List<ConstructionMaterialsDTO> result = constructionMaterialService.getAllConstructionMaterials();

		assertEquals(1, result.size());
		assertEquals("Steel", result.get(0).getConstructionMaterials());
	}

	@Test
	public void testGetConstructionMaterialById_Success() {
		when(constructionMaterialRepository.findById(1L)).thenReturn(Optional.of(constructionMaterial));

		Optional<ConstructionMaterials> result = constructionMaterialService.getConstructionMaterialById(1L);

		assertTrue(result.isPresent());
		assertEquals("Steel", result.get().getMaterial());
	}

	@Test
	public void testGetConstructionMaterialById_NotFound() {
		when(constructionMaterialRepository.findById(999L)).thenReturn(Optional.empty());

		Optional<ConstructionMaterials> result = constructionMaterialService.getConstructionMaterialById(999L);

		assertFalse(result.isPresent());
	}

	@Test
	public void testDeleteConstructionMaterialById_Success_NoContainers() {

		when(constructionMaterialRepository.existsById(1L)).thenReturn(true);
		when(constructionMaterialRepository.findById(1L)).thenReturn(Optional.of(constructionMaterial));
		when(containerRepository.findByConstructionMaterial(constructionMaterial)).thenReturn(new ArrayList<>());
		doNothing().when(constructionMaterialRepository).deleteById(1L);

		Object result = constructionMaterialService.deleteConstructionMaterialById(1L);

		assertEquals("Construction material deleted successfully!", result);
		verify(constructionMaterialRepository, times(1)).deleteById(1L);
	}

	@Test
	public void testDeleteConstructionMaterialById_Success_WithContainers() {
		Container container = new Container();
		container.setContainerId("CONTAINER123");

		List<Container> containers = new ArrayList<>();
		containers.add(container);
		when(constructionMaterialRepository.existsById(1L)).thenReturn(true);
		when(constructionMaterialRepository.findById(1L)).thenReturn(Optional.of(constructionMaterial));
		when(containerRepository.findByConstructionMaterial(constructionMaterial)).thenReturn(containers);
		String expectedErrorMessage = "Construction material is currently in use by the following container(s): "
				+ container.getContainerId();

		NotFoundException thrown = assertThrows(NotFoundException.class, () -> {
			constructionMaterialService.deleteConstructionMaterialById(1L);
		});

		assertEquals(expectedErrorMessage, thrown.getMessage());
	}



	@Test
	public void testDeleteConstructionMaterialById_NotFound() {

		when(constructionMaterialRepository.existsById(999L)).thenReturn(false);


		assertThrows(NotFoundException.class, () -> {
			constructionMaterialService.deleteConstructionMaterialById(999L);
		});



	}

}
