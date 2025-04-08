package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.*;
import ai.bzanalytics.logistics.flamingo.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContainerServiceImpl implements ContainerService {

	private final ContainerGradeRepository gradeRepository;

	private final ConstructionSizeRepository sizeRepository;

	private final ConstructionMaterialRepository constructionMaterialRepository;

	private final ContainerStatusRepository statusRepository;

	private final ContainerDamageTypeRepository damageTypeRepository;

	private final ContainerRepository containerRepository;

	private final GateInRepository gateInRepository;

	private final GateOutRepository gateOutRepository;

	public String addContainer(ContainerDTO containerDTO) {
		ConstructionSize size = sizeRepository.findBySize(containerDTO.getSize())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Size not found"));

		ConstructionMaterials constructionMaterial = constructionMaterialRepository
			.findByMaterial(containerDTO.getConstructionMaterial())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction material not found"));

		ContainerStatus status = statusRepository.findByStatus(containerDTO.getStatus())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Status not found"));
		ContainerGrade grade = gradeRepository.findByContainerGrade(containerDTO.getGrade())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Grade not found"));

		ContainerDamageType damageType = damageTypeRepository.findByDamageType(containerDTO.getDamageType())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Damage Type not found"));
		Container container = mapToContainer(containerDTO);
		containerRepository.save(container);
		return "Saved successfully";
	}

	public List<ContainerDTO> getAllContainers() {
		return containerRepository.findAll().stream().map(container -> {
			return ContainerDTO.builder()
					.id(container.getId())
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

	public Optional<ContainerDTO> getContainerById(Long id) {

		Optional<Container> container = containerRepository.findById(id);
		return container.map(value -> ContainerDTO.builder()
				.id(value.getId())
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

	public ContainerDTO mapToContainerDTO(Container container) {
		ContainerDTO dto = new ContainerDTO();
		dto.setId(container.getId());
		dto.setContainerId(container.getContainerId());
		dto.setVendorName(container.getVendorName());
		dto.setManufacturedDate(container.getManufacturedDate());
		dto.setCscDetail(container.getCscDetail());
		dto.setSize(container.getSize().getSize());
		dto.setConstructionMaterial(container.getConstructionMaterial().getMaterial());
		dto.setStatus(container.getStatus().getStatus());
		dto.setGrade(container.getGrade().getContainerGrade());
		dto.setDamageType(container.getDamageType().getDamageType());

		dto.setSuitableCargo(container.getSuitableCargo());
		dto.setGrossWeight(container.getGrossWeight());
		dto.setTireWeight(container.getTireWeight());
		dto.setCha(container.getCha());

		return dto;
	}

	public Container mapToContainer(ContainerDTO containerDTO) {
		Container container = new Container();
		container.setContainerId(containerDTO.getContainerId());
		container.setVendorName(containerDTO.getVendorName());
		container.setManufacturedDate(containerDTO.getManufacturedDate());
		container.setCscDetail(containerDTO.getCscDetail());
		ConstructionSize size = sizeRepository.findBySize(containerDTO.getSize())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Size not found"));
		container.setSize(size);

		ConstructionMaterials constructionMaterial = constructionMaterialRepository
			.findByMaterial(containerDTO.getConstructionMaterial())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction material not found"));
		container.setConstructionMaterial(constructionMaterial);

		ContainerStatus status = statusRepository.findByStatus(containerDTO.getStatus())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Status not found"));
		container.setStatus(status);

		ContainerGrade grade = gradeRepository.findByContainerGrade(containerDTO.getGrade())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Grade not found"));
		container.setGrade(grade);

		ContainerDamageType damageType = damageTypeRepository.findByDamageType(containerDTO.getDamageType())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Damage Type not found"));
		container.setDamageType(damageType);

		container.setSuitableCargo(containerDTO.getSuitableCargo());
		container.setGrossWeight(containerDTO.getGrossWeight());
		container.setTireWeight(containerDTO.getTireWeight());
		container.setCha(containerDTO.getCha());

		return container;
	}


	public void deleteContainer(Long containerId) {
		Optional<Container> containerOptional = containerRepository.findById(containerId);
		if (containerOptional.isPresent()) {
			Container container = containerOptional.get();
			List<GateIn> gateInList = gateInRepository.findAll();
			List<GateOut> gateOutList = gateOutRepository.findAll();
			boolean isAssociatedWithGateIn = gateInList.stream()
					.anyMatch(gateIn -> gateIn.getContainerList().contains(container));
			boolean isAssociatedWithGateOut = gateOutList.stream()
					.anyMatch(gateOut -> gateOut.getContainerList().contains(container));
			if (isAssociatedWithGateIn || isAssociatedWithGateOut) {
				throw new NotFoundException("Container is associated with a GateIn or GateOut and cannot be deleted.");
			}

			try {
				containerRepository.deleteById(containerId);
			} catch (Exception ex) {
				throw new NotFoundException("Error while deleting container.");
			}

		} else {
			throw new NotFoundException("Container not found.");
		}
	}

	public String updateContainer(Long containerId, ContainerDTO containerDTO) {
		Container existingContainer = containerRepository.findById(containerId)
				.orElseThrow(() -> new NotFoundException("Container not found"));
		List<GateIn> gateInList = gateInRepository.findAll();
		List<GateOut> gateOutList = gateOutRepository.findAll();

		boolean isAssociatedWithGateIn = gateInList.stream()
				.anyMatch(gateIn -> gateIn.getContainerList().contains(existingContainer));

		boolean isAssociatedWithGateOut = gateOutList.stream()
				.anyMatch(gateOut -> gateOut.getContainerList().contains(existingContainer));

		if (isAssociatedWithGateIn || isAssociatedWithGateOut) {
			throw new NotFoundException("Container is associated with a GateIn or GateOut and cannot be updated.");
		}

		existingContainer.setContainerId(containerDTO.getContainerId());
		existingContainer.setVendorName(containerDTO.getVendorName());
		existingContainer.setManufacturedDate(containerDTO.getManufacturedDate());
		existingContainer.setCscDetail(containerDTO.getCscDetail());
		ConstructionSize size = sizeRepository.findBySize(containerDTO.getSize())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Size not found"));
		existingContainer.setSize(size);

		ConstructionMaterials constructionMaterial = constructionMaterialRepository
				.findByMaterial(containerDTO.getConstructionMaterial())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction material not found"));
		existingContainer.setConstructionMaterial(constructionMaterial);

		ContainerStatus status = statusRepository.findByStatus(containerDTO.getStatus())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Status not found"));
		existingContainer.setStatus(status);

		ContainerGrade grade = gradeRepository.findByContainerGrade(containerDTO.getGrade())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Grade not found"));
		existingContainer.setGrade(grade);

		ContainerDamageType damageType = damageTypeRepository.findByDamageType(containerDTO.getDamageType())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Damage Type not found"));
		existingContainer.setDamageType(damageType);
		existingContainer.setSuitableCargo(containerDTO.getSuitableCargo());
		existingContainer.setGrossWeight(containerDTO.getGrossWeight());
		existingContainer.setTireWeight(containerDTO.getTireWeight());
		existingContainer.setCha(containerDTO.getCha());

		containerRepository.save(existingContainer);
		return "Container updated successfully!";
	}

	public List<ContainerDTO> searchContainersById(String searchQuery) {
		System.out.println(searchQuery+" searchQuery");
		List<Container> containers = containerRepository.findByContainerIdLikeSubstring(searchQuery + "%");

		if (containers.isEmpty()) {
			throw new NotFoundException("No containers found matching the search criteria.");
		}

		return containers.stream().map(container -> ContainerDTO.builder()
						.id(container.getId())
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
						.build())
				.collect(Collectors.toList());
	}

}