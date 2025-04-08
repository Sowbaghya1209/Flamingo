package ai.bzanalytics.logistics.flamingo.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.model.*;
import ai.bzanalytics.logistics.flamingo.repo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

public class ContainerServiceImplTest {

	@Mock
	private ContainerGradeRepository gradeRepository;

	@Mock
	private ConstructionSizeRepository sizeRepository;

	@Mock
	private ConstructionMaterialRepository constructionMaterialRepository;

	@Mock
	private ContainerStatusRepository statusRepository;

	@Mock
	private ContainerDamageTypeRepository damageTypeRepository;

	@Mock
	private ContainerRepository containerRepository;

	@InjectMocks
	private ContainerServiceImpl containerService;

	private ContainerDTO containerDTO;

	private ConstructionSize size;

	private ConstructionMaterials constructionMaterial;

	private ContainerStatus status;

	private ContainerGrade grade;

	private ContainerDamageType damageType;

	private Container container;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);

		containerDTO = new ContainerDTO();
		containerDTO.setContainerId("C123");
		containerDTO.setVendorName("Vendor");
		containerDTO.setSize("Medium");
		containerDTO.setConstructionMaterial("Steel");
		containerDTO.setStatus("Active");
		containerDTO.setGrade("A");
		containerDTO.setDamageType("Minor");
		containerDTO.setGrossWeight(1000.0);
		containerDTO.setTireWeight(50.0);
		containerDTO.setCha("CHA123");

		size = new ConstructionSize();
		size.setSize("Medium");

		constructionMaterial = new ConstructionMaterials();
		constructionMaterial.setMaterial("Steel");

		status = new ContainerStatus();
		status.setStatus("Active");

		grade = new ContainerGrade();
		grade.setContainerGrade("A");

		damageType = new ContainerDamageType();
		damageType.setDamageType("Minor");

	}

	@Test
	public void testAddContainer_Success() {

		when(sizeRepository.findBySize(anyString())).thenReturn(Optional.of(size));
		when(constructionMaterialRepository.findByMaterial(anyString())).thenReturn(Optional.of(constructionMaterial));
		when(statusRepository.findByStatus(anyString())).thenReturn(Optional.of(status));
		when(gradeRepository.findByContainerGrade(anyString())).thenReturn(Optional.of(grade));
		when(damageTypeRepository.findByDamageType(anyString())).thenReturn(Optional.of(damageType));

		container = containerService.mapToContainer(containerDTO);

		String result = containerService.addContainer(containerDTO);

		assertEquals("Saved successfully", result);
		verify(containerRepository, times(1)).save(any(Container.class));
	}

	@Test
	public void testAddContainer_SizeNotFound() {

		when(sizeRepository.findBySize(anyString())).thenReturn(Optional.empty());

		ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
			containerService.addContainer(containerDTO);
		});

		assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
		assertEquals("Size not found", exception.getReason());
	}

	@Test
	public void testGetAllContainers() {

		Container container = new Container();
		container.setContainerId("C123");
		container.setVendorName("Vendor");
		container.setSize(size);
		container.setConstructionMaterial(constructionMaterial);
		container.setStatus(status);
		container.setGrade(grade);
		container.setDamageType(damageType);
		container.setGrossWeight(1000.0);
		container.setTireWeight(50.0);
		container.setCha("CHA123");

		when(containerRepository.findAll()).thenReturn(List.of(container));

		List<ContainerDTO> containers = containerService.getAllContainers();

		assertNotNull(containers);
		assertEquals(1, containers.size());
		assertEquals("C123", containers.get(0).getContainerId());
	}

	@Test
	public void testGetContainerById_Found() {
		Container container = new Container();
		container.setId(1L);
		container.setContainerId("C123");
		container.setVendorName("Vendor");
		container.setSize(size);
		container.setConstructionMaterial(constructionMaterial);
		container.setStatus(status);
		container.setGrade(grade);
		container.setDamageType(damageType);
		container.setGrossWeight(1000.0);
		container.setTireWeight(50.0);
		container.setCha("CHA123");
		when(containerRepository.findById(anyLong())).thenReturn(Optional.of(container));
		Optional<ContainerDTO> result = containerService.getContainerById(1L);
		assertTrue(result.isPresent());
		assertEquals("C123", result.get().getContainerId());
		assertEquals(1L, result.get().getId());
	}

	@Test
	public void testGetContainerById_NotFound() {
		when(containerRepository.findByContainerId(anyString())).thenReturn(Optional.empty());

		Optional<ContainerDTO> result = containerService.getContainerById(1L);

		assertFalse(result.isPresent());
	}


}
