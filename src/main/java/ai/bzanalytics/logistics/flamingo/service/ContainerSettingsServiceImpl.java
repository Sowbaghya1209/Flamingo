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
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContainerSettingsServiceImpl implements ContainerSettingsService {

	private final ContainerGradeRepository containerGradeRepository;

	private final ContainerDamageTypeRepository containerDamageTypeRepository;

	private final ContainerMoveTypeRepository containerMoveTypeRepository;

	private final ContainerRepository containerRepository;

	private final ContainerService containerService;

	public List<ContainerGradeDTO> getAllContainerGrades() {
		return containerGradeRepository.findAll().stream().map(containerGrade -> {
			return ContainerGradeDTO.builder()
				.id(containerGrade.getId())
				.containerGrade(containerGrade.getContainerGrade())
				.build();
		}).collect(Collectors.toList());
	}

	public List<ContainerDamageTypeDTO> getAllContainerDamageTypes() {
		return containerDamageTypeRepository.findAll().stream().map(containerDamageType -> {
			return ContainerDamageTypeDTO.builder()
				.id(containerDamageType.getId())
				.damageType(containerDamageType.getDamageType())
				.build();
		}).collect(Collectors.toList());
	}

	public List<ContainerMoveTypeDTO> getAllContainerMoveTypes() {
		return containerMoveTypeRepository.findAll().stream().map(containerMoveType -> {
			return ContainerMoveTypeDTO.builder()
				.id(containerMoveType.getId())
				.moveType(containerMoveType.getMoveType())
				.build();
		}).collect(Collectors.toList());
	}

	public Object deleteContainerGradeById(Long id) {
		Optional<ContainerGrade> grade = containerGradeRepository.findById(id);
		if (grade.isPresent()) {
			List<Container> containersUsingGrade = containerRepository.findAllByGrade(grade.get());
			if (!containersUsingGrade.isEmpty()) {
				List<String> containerIds = containersUsingGrade.stream()
						.map(Container::getContainerId)
						.collect(Collectors.toList());
				String errorMessage = "Container grade is currently in use by the following container(s): "
						+ containerIds.stream()
						.map(String::valueOf)
						.collect(Collectors.joining(", "));
				throw new NotFoundException(errorMessage);
			}

			containerGradeRepository.deleteById(id);
			return "Container grade deleted successfully!";
		}
		throw new NotFoundException("Container grade not found!");
	}

	public Object deleteContainerDamageTypeById(Long id) {
		Optional<ContainerDamageType> containerDamageType = containerDamageTypeRepository.findById(id);
		if (containerDamageType.isPresent()) {
			List<Container> containersWithDamageType = containerRepository.findAllByDamageType(containerDamageType.get());
			if (!containersWithDamageType.isEmpty()) {
				List<String> containerIds = containersWithDamageType.stream()
						.map(Container::getContainerId)
						.collect(Collectors.toList());
				String errorMessage = "Container damage type is currently in use by the following container(s): "
						+ containerIds.stream()
						.map(String::valueOf)
						.collect(Collectors.joining(", "));
				throw new NotFoundException(errorMessage);
			}

			containerDamageTypeRepository.deleteById(id);
			return "Container damage type deleted successfully!";
		}

		throw new NotFoundException("Container damage type not found!");
	}

	public String deleteContainerMoveTypeById(Long id) {
		Optional<ContainerMoveType> containerMoveType = containerMoveTypeRepository.findById(id);
		if (containerMoveType.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Container move type not found");
		}
		containerMoveTypeRepository.deleteById(id);
		return "Container move type deleted successfully";
	}

	public String saveContainerGrade(ContainerGradeDTO containerGradeDTO) {
		Optional<ContainerGrade> existingGrade = containerGradeRepository
			.findByContainerGrade(containerGradeDTO.getContainerGrade());
		if (existingGrade.isEmpty()) {
			ContainerGrade containerGrade = new ContainerGrade();
			containerGrade.setContainerGrade(containerGradeDTO.getContainerGrade());
			containerGradeRepository.save(containerGrade);
			return "Container grade saved successfully";
		}
		throw new NotFoundException("Container grade already present");
	}

	public String saveContainerDamageType(ContainerDamageTypeDTO containerDamageTypeDTO) {
		Optional<ContainerDamageType> existingDamageType = containerDamageTypeRepository
			.findByDamageType(containerDamageTypeDTO.getDamageType());
		if (existingDamageType.isEmpty()) {
			ContainerDamageType containerDamageType = new ContainerDamageType();
			containerDamageType.setDamageType(containerDamageTypeDTO.getDamageType());
			containerDamageTypeRepository.save(containerDamageType);
			return "Container damage type saved successfully";
		}
		throw new NotFoundException("Container damage type already present");
	}

	public String saveContainerMoveType(ContainerMoveTypeDTO containerMoveTypeDTO) {
		Optional<ContainerMoveType> existingMoveType = containerMoveTypeRepository
			.findByMoveType(containerMoveTypeDTO.getMoveType());
		if (existingMoveType.isEmpty()) {
			ContainerMoveType containerMoveType = new ContainerMoveType();
			containerMoveType.setMoveType(containerMoveTypeDTO.getMoveType());
			containerMoveTypeRepository.save(containerMoveType);
			return "Container move type saved successfully";
		}
		throw new NotFoundException("Container move type already present");
	}

}
