package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.TrailerMovementDTO;
import ai.bzanalytics.logistics.flamingo.model.ContainerStatus;
import ai.bzanalytics.logistics.flamingo.model.TrailerMovement;
import ai.bzanalytics.logistics.flamingo.repo.TrailerMovementRepository;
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
public class TrailerMovementServiceImpl implements TrailerMovementService {

	private TrailerMovementRepository trailerMovementRepository;

	public void storeTrailerMovement(String trailerMovements) {
		try {
			TrailerMovement trailerMovement = TrailerMovement.builder().movementType(trailerMovements).build();
			trailerMovementRepository.save(trailerMovement);
		}
		catch (Exception e) {
			System.err.println("Error saving construction statuses: " + e.getMessage());
			throw new RuntimeException("Failed to save construction statuses", e);
		}
	}

	public List<TrailerMovementDTO> getAllTrailerMovements() {
		// Fetch all trailer movements from the database
		List<TrailerMovement> trailerMovements = trailerMovementRepository.findAll();

		// Convert the list of TrailerMovement entities to TrailerMovementDTOs
		return trailerMovements.stream()
			.map(trailerMovement -> new TrailerMovementDTO(trailerMovement.getId(), trailerMovement.getMovementType()))
			.collect(Collectors.toList());
	}

	// Get a specific trailer movement by ID
	public Optional<TrailerMovement> getTrailerMovementById(Long id) {
		return trailerMovementRepository.findById(id);
	}

	// Delete a trailer movement by ID
	public String deleteTrailerMovementById(Long id) {
		if (trailerMovementRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Trailer movement not found!");
		}
		trailerMovementRepository.deleteById(id);
		return "Trailer movement deleted successfully!";
	}

}
