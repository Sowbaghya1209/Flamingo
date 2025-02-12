package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionSizeDTO;
import ai.bzanalytics.logistics.flamingo.model.ConstructionMaterials;
import ai.bzanalytics.logistics.flamingo.model.ConstructionSize;
import ai.bzanalytics.logistics.flamingo.repo.ConstructionSizeRepository;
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
public class ConstructionSizeServiceImpl implements ConstructionSizeService {

	private ConstructionSizeRepository constructionSizeRepository;

	public void saveConstructionSize(String sizes) {
		try {
			ConstructionSize constructionSize = ConstructionSize.builder().size(sizes).build();
			constructionSizeRepository.save(constructionSize);
		}
		catch (Exception e) {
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

	public String deleteConstructionSizeById(Long id) {
		if (!constructionSizeRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction size not found!");
		}
		constructionSizeRepository.deleteById(id);
		return "Construction size deleted successfully!";
	}

}
