package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.model.*;
import ai.bzanalytics.logistics.flamingo.repo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ContainerServiceIml implements ContainerService {

	@Autowired
	private ContainerGradeRepository gradeRepository;

	@Autowired
	private ConstructionSizeRepository sizeRepository;

	@Autowired
	private ConstructionMaterialRepository constructionMaterialRepository;

	@Autowired
	private ContainerStatusRepository statusRepository;

	@Autowired
	private ContainerDamageTypeRepository damageTypeRepository;

	@Autowired
	private ContainerRepository containerRepository;

	public String addContainer(ContainerDTO containerDTO) {
		// Lookup master entities based on string values
		ConstructionSize size = sizeRepository.findBySize(containerDTO.getSize())
			.orElseThrow(() -> new RuntimeException("Size not found"));

		ConstructionMaterials constructionMaterial = constructionMaterialRepository
			.findByMaterial(containerDTO.getConstructionMaterial())
			.orElseThrow(() -> new RuntimeException("Construction material not found"));

		ContainerStatus status = statusRepository.findByStatus(containerDTO.getStatus())
			.orElseThrow(() -> new RuntimeException("Status not found"));
		ContainerGrade grade = gradeRepository.findByContainerGrade(containerDTO.getGrade())
			.orElseThrow(() -> new RuntimeException("Grade not found"));

		ContainerDamageType damageType = damageTypeRepository.findByDamageType(containerDTO.getDamageType())
			.orElseThrow(() -> new RuntimeException("Damage Type not found"));
		Container container = new Container();
		container.setContainerId(containerDTO.getContainerId());
		container.setVendorName(containerDTO.getVendorName());
		container.setManufacturedDate(containerDTO.getManufacturedDate());
		container.setCscDetail(containerDTO.getCscDetail());
		container.setSize(size);
		container.setConstructionMaterial(constructionMaterial);
		container.setStatus(status);
		container.setDamageType(damageType);
		container.setGrade(grade);
		container.setSuitableCargo(containerDTO.getSuitableCargo());
		container.setGrossWeight(containerDTO.getGrossWeight());
		container.setTireWeight(containerDTO.getTireWeight());
		container.setCha(containerDTO.getCha());
		containerRepository.save(container);
		return "Saved successfully";
	}

	public List<ContainerDTO> getAllContainers() {
		return containerRepository.findAll().stream().map(container -> {
			return ContainerDTO.builder()
				.containerId(container.getContainerId())
				.vendorName(container.getVendorName())
				.constructionMaterial(container.getConstructionMaterial().getMaterial())
				.cscDetail(container.getCscDetail())
				.size(container.getSize().getSize())
				.manufacturedDate(container.getManufacturedDate())
				.damageType(container.getDamageType().getDamageType())
				.status(container.getStatus().getStatus())
				.suitableCargo(container.getSuitableCargo())
				.tireWeight(container.getTireWeight())
				.grossWeight(container.getGrossWeight())
				.cha(container.getCha())
				.grade(container.getGrade().getContainerGrade())
				.damageType(container.getDamageType().getDamageType())
				.build();
		}).collect(Collectors.toList());
	}

	public Optional<ContainerDTO> getContainerById(String id) {

		Optional<Container> container = containerRepository.findByContainerId(id);
		return container.map(value -> ContainerDTO.builder()
			.containerId(value.getContainerId())
			.vendorName(value.getVendorName())
			.constructionMaterial(value.getConstructionMaterial().getMaterial())
			.cscDetail(value.getCscDetail())
			.size(value.getSize().getSize())
			.manufacturedDate(value.getManufacturedDate())
			.damageType(value.getDamageType().getDamageType())
			.status(value.getStatus().getStatus())
			.suitableCargo(value.getSuitableCargo())
			.tireWeight(value.getTireWeight())
			.grossWeight(value.getGrossWeight())
			.cha(value.getCha())
			.grade(value.getGrade().getContainerGrade())
			.damageType(value.getDamageType().getDamageType())
			.build());
	}

}