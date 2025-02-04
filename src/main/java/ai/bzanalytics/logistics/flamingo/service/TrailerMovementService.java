package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.TrailerMovementDTO;
import ai.bzanalytics.logistics.flamingo.model.TrailerMovement;

import java.util.List;
import java.util.Optional;

public interface TrailerMovementService {

	public void storeTrailerMovement(String trailerMovements);

	public List<TrailerMovementDTO> getAllTrailerMovements();

	public Optional<TrailerMovement> getTrailerMovementById(Long id);

	public String deleteTrailerMovementById(Long id);

}
