package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDamageTypeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerGradeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerMoveTypeDTO;
import ai.bzanalytics.logistics.flamingo.model.ContainerDamageType;
import ai.bzanalytics.logistics.flamingo.model.ContainerGrade;
import ai.bzanalytics.logistics.flamingo.model.ContainerMoveType;
import ai.bzanalytics.logistics.flamingo.repo.ContainerDamageTypeRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerGradeRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerMoveTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContainerSettingsServiceImpl implements ContainerSettingsService {

	private ContainerGradeRepository containerGradeRepository;

	private ContainerDamageTypeRepository containerDamageTypeRepository;

	private ContainerMoveTypeRepository containerMoveTypeRepository;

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

	public String deleteContainerGradeById(Long id) {
		Optional<ContainerGrade> containerGrade = containerGradeRepository.findById(id);
		if (containerGrade.isPresent()) {
			containerGradeRepository.deleteById(id);
			return "Container grade deleted successfully";
		}
		else
			return "Container grade not found";
	}

	public String deleteContainerDamageTypeById(Long id) {
		Optional<ContainerDamageType> containerDamageType = containerDamageTypeRepository.findById(id);
		if (containerDamageType.isPresent()) {
			containerDamageTypeRepository.deleteById(id);
			return "Container damage type deleted successfully";
		}
		else
			return "Container damage type not found";
	}

	public String deleteContainerMoveTypeById(Long id) {
		Optional<ContainerMoveType> containerMoveType = containerMoveTypeRepository.findById(id);
		if (containerMoveType.isPresent()) {
			containerMoveTypeRepository.deleteById(id);
			return "Container move type deleted successfully";
		}
		else
			return "Container move type not found";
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
		return "Container grade already present";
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
		return "Container damage type already present";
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
		return "Container move type already present";
	}

}
