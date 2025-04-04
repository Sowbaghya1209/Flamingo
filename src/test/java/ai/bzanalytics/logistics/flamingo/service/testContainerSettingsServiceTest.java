package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDamageTypeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerGradeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerMoveTypeDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.ContainerDamageType;
import ai.bzanalytics.logistics.flamingo.model.ContainerGrade;
import ai.bzanalytics.logistics.flamingo.model.ContainerMoveType;
import ai.bzanalytics.logistics.flamingo.repo.ContainerDamageTypeRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerGradeRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerMoveTypeRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class testContainerSettingsServiceTest {

	@Mock
	private ContainerGradeRepository containerGradeRepository;

	@Mock
	private ContainerDamageTypeRepository containerDamageTypeRepository;

	@Mock
	private ContainerMoveTypeRepository containerMoveTypeRepository;

	@Mock
	private ContainerRepository containerRepository;

	@InjectMocks
	private ContainerSettingsServiceImpl containerSettingsService;

	@Mock
	private ContainerService containerService;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void testGetAllContainerGrades() {
		ContainerGrade grade1 = new ContainerGrade();
		grade1.setId(1L);
		grade1.setContainerGrade("A");
		ContainerGrade grade2 = new ContainerGrade();
		grade2.setId(2L);
		grade2.setContainerGrade("B");

		when(containerGradeRepository.findAll()).thenReturn(List.of(grade1, grade2));

		List<ContainerGradeDTO> result = containerSettingsService.getAllContainerGrades();

		assertEquals(2, result.size());
		assertEquals("A", result.get(0).getContainerGrade());
		assertEquals("B", result.get(1).getContainerGrade());
	}

	@Test
	public void testGetAllContainerDamageTypes() {

		ContainerDamageType containerDamageType1 = new ContainerDamageType();
		containerDamageType1.setId(1L);
		containerDamageType1.setDamageType("Minor");

		ContainerDamageType containerDamageType2 = new ContainerDamageType();
		containerDamageType2.setId(2L);
		containerDamageType2.setDamageType("Major");

		when(containerDamageTypeRepository.findAll()).thenReturn(List.of(containerDamageType1, containerDamageType2));

		List<ContainerDamageTypeDTO> result = containerSettingsService.getAllContainerDamageTypes();

		assertEquals(2, result.size());
		assertEquals("Minor", result.get(0).getDamageType());
		assertEquals("Major", result.get(1).getDamageType());
	}

	@Test
	public void testGetAllContainerMoveTypes() {
		ContainerMoveType containerMoveType1 = new ContainerMoveType();
		containerMoveType1.setId(1L);
		containerMoveType1.setMoveType("Transport");

		ContainerMoveType containerMoveType2 = new ContainerMoveType();
		containerMoveType2.setId(2L);
		containerMoveType2.setMoveType("Storage");

		when(containerMoveTypeRepository.findAll()).thenReturn(List.of(containerMoveType1, containerMoveType2));

		List<ContainerMoveTypeDTO> result = containerSettingsService.getAllContainerMoveTypes();
		assertEquals(2, result.size());
		assertEquals("Transport", result.get(0).getMoveType());
		assertEquals("Storage", result.get(1).getMoveType());
	}
	@Test
	public void testDeleteContainerGradeById_Used() {
		ContainerGrade grade = new ContainerGrade();
		grade.setId(1L);
		grade.setContainerGrade("A");

		Container container = new Container();
		container.setGrade(grade);
		container.setContainerId("C123");
		List<Container> containers = List.of(container);
		List<String> containerIds = containers.stream()
				.map(Container::getContainerId)
				.collect(Collectors.toList());
		String expectedErrorMessage = "Container grade is currently in use by the following container(s): "
				+ String.join(", ", containerIds);
		when(containerGradeRepository.findById(1L)).thenReturn(Optional.of(grade));
		when(containerRepository.findAllByGrade(grade)).thenReturn(containers);
		NotFoundException thrown = assertThrows(NotFoundException.class, () -> {
			containerSettingsService.deleteContainerGradeById(1L);
		});

		assertEquals(expectedErrorMessage, thrown.getMessage());
	}


	@Test
	public void testDeleteContainerGradeById_NotUsed() {

		ContainerGrade grade = new ContainerGrade();
		grade.setId(1L);
		grade.setContainerGrade("A");

		when(containerGradeRepository.findById(1L)).thenReturn(Optional.of(grade));
		when(containerRepository.findAllByGrade(grade)).thenReturn(new ArrayList<>());

		Object result = containerSettingsService.deleteContainerGradeById(1L);

		assertEquals("Container grade deleted successfully!", result);
	}

	@Test
	public void testDeleteContainerDamageTypeById_Used() {
		ContainerDamageType damageType = new ContainerDamageType();
		damageType.setId(1L);
		damageType.setDamageType("Minor");

		Container container = new Container();
		container.setContainerId("C123");
		container.setDamageType(damageType);
		List<Container> containers = List.of(container);
		List<String> containerIds = containers.stream()
				.map(Container::getContainerId)
				.collect(Collectors.toList());
		String expectedErrorMessage = "Container damage type is currently in use by the following container(s): "
				+ String.join(", ", containerIds);
		when(containerDamageTypeRepository.findById(1L)).thenReturn(Optional.of(damageType));
		when(containerRepository.findAllByDamageType(damageType)).thenReturn(containers);
		NotFoundException thrown = assertThrows(NotFoundException.class, () -> {
			containerSettingsService.deleteContainerDamageTypeById(1L);
		});

		assertEquals(expectedErrorMessage, thrown.getMessage());
	}


	@Test
	public void testDeleteContainerMoveTypeById_Exists() {

		ContainerMoveType moveType = new ContainerMoveType();
		moveType.setId(1L);
		moveType.setMoveType("Transport");

		when(containerMoveTypeRepository.findById(1L)).thenReturn(Optional.of(moveType));

		Object result = containerSettingsService.deleteContainerMoveTypeById(1L);

		assertEquals("Container move type deleted successfully", result);
	}

	@Test
	public void testSaveContainerGrade_New() {

		ContainerGradeDTO gradeDTO = new ContainerGradeDTO();
		gradeDTO.setContainerGrade("A");

		when(containerGradeRepository.findByContainerGrade("A")).thenReturn(Optional.empty());

		String result = containerSettingsService.saveContainerGrade(gradeDTO);

		assertEquals("Container grade saved successfully", result);
	}

	@Test
	public void testSaveContainerGrade_Exists() {

		ContainerGradeDTO gradeDTO = new ContainerGradeDTO();
		gradeDTO.setContainerGrade("A");

		ContainerGrade existingGrade = new ContainerGrade();
		existingGrade.setContainerGrade("A");

		when(containerGradeRepository.findByContainerGrade("A")).thenReturn(Optional.of(existingGrade));

		assertThrows(NotFoundException.class, () -> {
			containerSettingsService.saveContainerGrade(gradeDTO);
		});


	}

	@Test
	public void testSaveContainerDamageType_New() {

		ContainerDamageTypeDTO damageTypeDTO = new ContainerDamageTypeDTO();
		damageTypeDTO.setDamageType("Minor");

		when(containerDamageTypeRepository.findByDamageType("Minor")).thenReturn(Optional.empty());

		String result = containerSettingsService.saveContainerDamageType(damageTypeDTO);

		assertEquals("Container damage type saved successfully", result);
	}

	@Test
	public void testSaveContainerMoveType_New() {

		ContainerMoveTypeDTO moveTypeDTO = new ContainerMoveTypeDTO();
		moveTypeDTO.setMoveType("Transport");

		when(containerMoveTypeRepository.findByMoveType("Transport")).thenReturn(Optional.empty());

		String result = containerSettingsService.saveContainerMoveType(moveTypeDTO);

		assertEquals("Container move type saved successfully", result);
	}

}
