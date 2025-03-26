package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionSizeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.ConstructionMaterials;
import ai.bzanalytics.logistics.flamingo.model.ConstructionSize;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.ContainerDamageType;
import ai.bzanalytics.logistics.flamingo.repo.ConstructionSizeRepository;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConstructionSizeServiceImpl implements ConstructionSizeService {

	private final ConstructionSizeRepository constructionSizeRepository;

	private final ContainerRepository containerRepository;

	private final ContainerService containerService;

	public void saveConstructionSize(String sizes) {
		try {
			ConstructionSize constructionSize = ConstructionSize.builder().size(sizes).build();
			constructionSizeRepository.save(constructionSize);
		} catch (Exception e) {
			System.err.println("Error saving construction size: " + e.getMessage());
			throw new RuntimeException("Failed to save construction size", e);
		}
	}

	// Get all construction sizes and convert them to DTOs
	public List<ConstructionSizeDTO> getAllConstructionSizes() {
		// Fetch all construction sizes from the database
		List<ConstructionSize> constructionSizes = constructionSizeRepository.findAll();

		// Convert each ConstructionSize to ConstructionSizeDTO
		return constructionSizes.stream()
				.map(constructionSize -> new ConstructionSizeDTO(constructionSize.getId(), constructionSize.getSize()))
				.collect(Collectors.toList());
	}

	// Get a specific construction size by ID
	public Optional<ConstructionSize> getConstructionSizeById(Long id) {
		return constructionSizeRepository.findById(id);
	}

	public Object deleteConstructionSizeById(Long id) {
		Optional<ConstructionSize> constructionSize = constructionSizeRepository.findById(id);
		if (constructionSize.isPresent()) {
				List<Container> constructionSizeList = containerRepository
						.findBySize(constructionSize.get());
				if (!constructionSizeList.isEmpty()) {
					List<ContainerDTO> containerDTOs = new ArrayList<>();
					for (Container container : constructionSizeList) {
						ContainerDTO containerDTO = containerService.mapToContainerDTO(container);
						System.out.println("containerDTO" +containerDTO);
						containerDTOs.add(containerDTO);
					}

					return containerDTOs;
				}
				constructionSizeRepository.deleteById(id);
				return "Construction size deleted successfully!";
			}
			throw new NotFoundException("Construction size not found!");
		}

	}

