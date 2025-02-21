package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.TrailerMovementDTO;
import ai.bzanalytics.logistics.flamingo.model.TrailerMovement;
import ai.bzanalytics.logistics.flamingo.repo.TrailerMovementRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TrailerMovementServiceImplTest {

	@Mock
	private TrailerMovementRepository trailerMovementRepository;

	@InjectMocks
	private TrailerMovementServiceImpl trailerMovementService;

	@Test
	public void testStoreTrailerMovement_Success() {

		String movementType = "Transport";

		trailerMovementService.storeTrailerMovement(movementType);

		verify(trailerMovementRepository, times(1)).save(any(TrailerMovement.class));
	}

	@Test
	public void testStoreTrailerMovement_Failure() {
		String movementType = "Transport";

		doThrow(new RuntimeException("Failed to save")).when(trailerMovementRepository)
			.save(any(TrailerMovement.class));

		RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
			trailerMovementService.storeTrailerMovement(movementType);
		});

		assertEquals("Failed to save construction statuses", thrown.getMessage());
	}

	@Test
	public void testGetAllTrailerMovements() {
		TrailerMovement movement1 = new TrailerMovement();
		movement1.setId(1L);
		movement1.setMovementType("Transport");

		TrailerMovement movement2 = new TrailerMovement();
		movement2.setId(2L);
		movement2.setMovementType("Delivery");

		when(trailerMovementRepository.findAll()).thenReturn(List.of(movement1, movement2));

		List<TrailerMovementDTO> result = trailerMovementService.getAllTrailerMovements();
		assertEquals(2, result.size());
		assertEquals("Transport", result.get(0).getMovementType());
		assertEquals("Delivery", result.get(1).getMovementType());
	}

	@Test
	public void testGetTrailerMovementById_Found() {
		TrailerMovement trailerMovement = new TrailerMovement();
		trailerMovement.setId(1L);
		trailerMovement.setMovementType("Transport");

		when(trailerMovementRepository.findById(1L)).thenReturn(Optional.of(trailerMovement));

		Optional<TrailerMovement> result = trailerMovementService.getTrailerMovementById(1L);
		assertTrue(result.isPresent());
		assertEquals("Transport", result.get().getMovementType());
	}

	@Test
	public void testGetTrailerMovementById_NotFound() {

		when(trailerMovementRepository.findById(999L)).thenReturn(Optional.empty());

		Optional<TrailerMovement> result = trailerMovementService.getTrailerMovementById(999L);

		assertFalse(result.isPresent());
	}

	@Test
	public void testDeleteTrailerMovementById_Success() {
		TrailerMovement trailerMovement = new TrailerMovement();
		trailerMovement.setId(1L);
		trailerMovement.setMovementType("Transport");

		when(trailerMovementRepository.existsById(1L)).thenReturn(true);

		String result = trailerMovementService.deleteTrailerMovementById(1L);

		verify(trailerMovementRepository, times(1)).deleteById(1L);
		assertEquals("Trailer movement deleted successfully!", result);
	}

	@Test
	public void testDeleteTrailerMovementById_NotFound() {

		when(trailerMovementRepository.existsById(999L)).thenReturn(false);
		ResponseStatusException thrown = assertThrows(ResponseStatusException.class, () -> {
			trailerMovementService.deleteTrailerMovementById(999L);
		});

		assertEquals(HttpStatus.NOT_FOUND, thrown.getStatusCode());

	}

}
