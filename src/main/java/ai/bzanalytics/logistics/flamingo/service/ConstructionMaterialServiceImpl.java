package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionMaterialsDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.ConstructionMaterials;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.repo.ConstructionMaterialRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConstructionMaterialServiceImpl implements ConstructionMaterialService {

	private final ConstructionMaterialRepository constructionMaterialRepository;

	private final ContainerRepository containerRepository;

	private final ContainerService containerService;

	public void storeConstructionMaterials(String materials) {
		try {
			ConstructionMaterials constructionMaterial = ConstructionMaterials.builder().material(materials).build();
			constructionMaterialRepository.save(constructionMaterial);

		}
		catch (Exception e) {
			System.err.println("Error storing construction material: " + e.getMessage());
			throw new RuntimeException("Failed to store construction material", e);
		}
	}

	public List<ConstructionMaterialsDTO> getAllConstructionMaterials() {

		List<ConstructionMaterials> constructionMaterials = constructionMaterialRepository.findAll();

		return constructionMaterials.stream()
			.map(constructionMaterial -> new ConstructionMaterialsDTO(constructionMaterial.getId(),
					constructionMaterial.getMaterial()))
			.collect(Collectors.toList());
	}

	public Optional<ConstructionMaterials> getConstructionMaterialById(Long id) {
		return constructionMaterialRepository.findById(id);
	}

	public Object deleteConstructionMaterialById(Long id) {
		if (constructionMaterialRepository.existsById(id)) {
			ConstructionMaterials material = constructionMaterialRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Construction material not found"));
			List<Container> containersUsingMaterial = containerRepository.findByConstructionMaterial(material);
			if (!containersUsingMaterial.isEmpty()) {
				List<String> containerIds = containersUsingMaterial.stream()
						.map(Container::getContainerId)
						.collect(Collectors.toList());

				String errorMessage = "Construction material is currently in use by the following container(s): "
						+ containerIds.stream()
						.map(String::valueOf)
						.collect(Collectors.joining(", "));

				throw new NotFoundException(errorMessage);
			}
			constructionMaterialRepository.deleteById(id);
			return "Construction material deleted successfully!";
		}

		throw new NotFoundException("Construction material not found!");
	}

}
