package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionMaterialsDTO;
import ai.bzanalytics.logistics.flamingo.dto.ConstructionSizeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerStatusDTO;
import ai.bzanalytics.logistics.flamingo.dto.TrailerMovementDTO;
import ai.bzanalytics.logistics.flamingo.service.ConstructionMaterialService;
import ai.bzanalytics.logistics.flamingo.service.ConstructionSizeService;
import ai.bzanalytics.logistics.flamingo.service.ContainerStatusService;
import ai.bzanalytics.logistics.flamingo.service.TrailerMovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ContainerController {

	private final TrailerMovementService trailerMovementService;
	private final ConstructionMaterialService constructionMaterialsService;

	private final ContainerStatusService containerStatusService;

	private final ConstructionSizeService constructionSizeService;

	@PostMapping("/storeTrailerMovement")
	public String storeTrailerMovementData(@RequestBody TrailerMovementDTO requestData) {
		try {
			if (requestData != null) {
				trailerMovementService.storeTrailerMovement(requestData.getMovementType());
				return "Data stored successfully!";
			}
			else {
				return "Enter valid data!";
			}
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error storing TrailerMovement: " + e.getMessage(), e);
		}
	}

	@PostMapping("/storeConstructionMaterials")
	public String storeConstructionMaterialsData(@RequestBody ConstructionMaterialsDTO requestData) {
		try {
			constructionMaterialsService.storeConstructionMaterials(requestData.getConstructionMaterials());
			return "Data stored successfully!";
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error storing materials: " + e.getMessage(), e);
		}
	}

	@PostMapping("/storeContainerStatus")
	public String storeContainerStatusData(@RequestBody ContainerStatusDTO requestData) {
		try {
			containerStatusService.storeContainerStatus(requestData.getContainerStatus());
			return "Data stored successfully!";
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error storing container status: " + e.getMessage(), e);
		}
	}

	@PostMapping("/storeConstructionSizes")
	public String storeConstructionSizes(@RequestBody ConstructionSizeDTO requestData) {
		try {
			constructionSizeService.saveConstructionSize(requestData.getConstructionSize());
			return "Data stored successfully!";
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error storing construction size: " + e.getMessage(), e);
		}
	}

	@GetMapping("/trailerMovements")
	public List<TrailerMovementDTO> getAllTrailerMovements() {
		try {
			return trailerMovementService.getAllTrailerMovements();
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving trailer movements: " + e.getMessage(), e);
		}
	}

	@GetMapping("/constructionMaterials")
	public List<ConstructionMaterialsDTO> getAllConstructionMaterials() {
		try {
			return constructionMaterialsService.getAllConstructionMaterials();
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving construction materials: " + e.getMessage(), e);
		}
	}

	@GetMapping("/containerStatuses")
	public List<ContainerStatusDTO> getAllContainerStatuses() {
		try {
			return containerStatusService.getAllContainerStatuses();
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving container statuses: " + e.getMessage(), e);
		}
	}

	@GetMapping("/constructionSizes")
	public List<ConstructionSizeDTO> getAllConstructionSizes() {
		try {
			return constructionSizeService.getAllConstructionSizes();
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving construction sizes: " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/containerStatus/{id}")
	public Object deleteContainerStatus(@PathVariable Long id) {
		try {
			return containerStatusService.deleteContainerStatusById(id);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Container status not found" + e.getMessage(), e);
		}
	}

	@DeleteMapping("/constructionMaterial/{id}")
	public Object deleteConstructionMaterial(@PathVariable Long id) {
		try {
			return constructionMaterialsService.deleteConstructionMaterialById(id);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction material not found " + e.getMessage(),
					e);
		}
	}

	@DeleteMapping("/trailerMovements/{id}")
	public String deleteTrailerMovements(@PathVariable Long id) {
		try {
			return trailerMovementService.deleteTrailerMovementById(id);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Trailer movement not found " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/constructionSize/{id}")
	public Object deleteConstructionSize(@PathVariable Long id) {
		try {
			return constructionSizeService.deleteConstructionSizeById(id);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction size not found " + e.getMessage(), e);
		}
	}

}
