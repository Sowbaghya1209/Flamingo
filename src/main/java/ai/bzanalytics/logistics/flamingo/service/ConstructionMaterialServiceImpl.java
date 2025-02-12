package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionMaterialsDTO;
import ai.bzanalytics.logistics.flamingo.model.ConstructionMaterials;
import ai.bzanalytics.logistics.flamingo.model.OneTimePassword;
import ai.bzanalytics.logistics.flamingo.repo.ConstructionMaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConstructionMaterialServiceImpl implements ConstructionMaterialService {

	private ConstructionMaterialRepository constructionMaterialRepository;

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

	// Get a specific construction material by ID
	public Optional<ConstructionMaterials> getConstructionMaterialById(Long id) {
		return constructionMaterialRepository.findById(id);
	}

	public String deleteConstructionMaterialById(Long id) {
		if (!constructionMaterialRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction material not found!");
		}
		constructionMaterialRepository.deleteById(id);
		return "Construction material deleted successfully!";

	}

}
