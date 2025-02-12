package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ConstructionMaterialsDTO;
import ai.bzanalytics.logistics.flamingo.dto.ConstructionSizeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerStatusDTO;
import ai.bzanalytics.logistics.flamingo.dto.TrailerMovementDTO;
import ai.bzanalytics.logistics.flamingo.model.ConstructionMaterials;
import ai.bzanalytics.logistics.flamingo.model.ConstructionSize;
import ai.bzanalytics.logistics.flamingo.model.ContainerStatus;
import ai.bzanalytics.logistics.flamingo.model.TrailerMovement;
import ai.bzanalytics.logistics.flamingo.service.ConstructionMaterialService;
import ai.bzanalytics.logistics.flamingo.service.ConstructionSizeService;
import ai.bzanalytics.logistics.flamingo.service.ContainerStatusService;
import ai.bzanalytics.logistics.flamingo.service.TrailerMovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ContainerController {

	final private TrailerMovementService trailerMovementService;

	final private ConstructionMaterialService constructionMaterialsService;

	final private ContainerStatusService containerStatusService;

	final private ConstructionSizeService constructionSizeService;

	@PostMapping("/storeTrailerMovement")
	public String storeTrailerMovementData(@RequestBody TrailerMovementDTO requestData) {
		try {
			// Store trailer movements
			if (requestData != null) {
				trailerMovementService.storeTrailerMovement(requestData.getMovementType());
				return "Data stored successfully!";
			}
			else {
				return "Enter valid data!";
			}
		}
		catch (Exception e) {
			return "Error storing data: " + e.getMessage();
		}
	}

	@PostMapping("/storeConstructionMaterials")
	public String storeConstructionMaterialsData(@RequestBody ConstructionMaterialsDTO requestData) {
		try {
			// Store construction materials
			constructionMaterialsService.storeConstructionMaterials(requestData.getConstructionMaterials());
			return "Data stored successfully!";
		}
		catch (Exception e) {
			return "Error storing data: " + e.getMessage();
		}
	}

	@PostMapping("/storeContainerStatus")
	public String storeContainerStatusData(@RequestBody ContainerStatusDTO requestData) {
		try {
			// Store container statuses
			containerStatusService.storeContainerStatus(requestData.getContainerStatus());
			return "Data stored successfully!";
		}
		catch (Exception e) {
			return "Error storing data: " + e.getMessage();
		}
	}

	@PostMapping("/storeConstructionSizes")
	public String storeConstructionSizes(@RequestBody ConstructionSizeDTO requestData) {
		try {
			// Store construction sizes
			constructionSizeService.saveConstructionSize(requestData.getConstructionSize());

			return "Data stored successfully!";
		}
		catch (Exception e) {
			return "Error storing data: " + e.getMessage();
		}
	}

	@GetMapping("/trailerMovements")
	public List<TrailerMovementDTO> getAllTrailerMovements() {
		return trailerMovementService.getAllTrailerMovements();
	}

	@GetMapping("/constructionMaterials")
	public List<ConstructionMaterialsDTO> getAllConstructionMaterials() {
		return constructionMaterialsService.getAllConstructionMaterials();
	}

	@GetMapping("/containerStatuses")
	public List<ContainerStatusDTO> getAllContainerStatuses() {
		return containerStatusService.getAllContainerStatuses();
	}

	@GetMapping("/constructionSizes")
	public List<ConstructionSizeDTO> getAllConstructionSizes() {
		return constructionSizeService.getAllConstructionSizes();
	}

	@DeleteMapping("/containerStatus/{id}")
	public String deleteContainerStatus(@PathVariable Long id) {
		return containerStatusService.deleteContainerStatusById(id);

	}

	@DeleteMapping("/constructionMaterial/{id}")
	public String deleteConstructionMaterial(@PathVariable Long id) {
		return constructionMaterialsService.deleteConstructionMaterialById(id);

	}

	@DeleteMapping("/trailerMovements/{id}")
	public String deleteTrailerMovements(@PathVariable Long id) {
		return trailerMovementService.deleteTrailerMovementById(id);

	}

	@DeleteMapping("/constructionSize/{id}")
	public String deleteConstructionSize(@PathVariable Long id) {
		return constructionSizeService.deleteConstructionSizeById(id);

	}

}
