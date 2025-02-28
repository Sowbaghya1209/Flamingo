package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.ConstructionMaterialsDTO;
import ai.bzanalytics.logistics.flamingo.dto.ConstructionSizeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerStatusDTO;
import ai.bzanalytics.logistics.flamingo.dto.TrailerMovementDTO;
import ai.bzanalytics.logistics.flamingo.service.ConstructionMaterialService;
import ai.bzanalytics.logistics.flamingo.service.ConstructionSizeService;
import ai.bzanalytics.logistics.flamingo.service.ContainerStatusService;
import ai.bzanalytics.logistics.flamingo.service.TrailerMovementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "ContainerSettings-v1", description = "Container Settings Operations")
@RestController
@RequestMapping("/api/V1/")
@RequiredArgsConstructor
public class ContainerController {

	private final TrailerMovementService trailerMovementService;
	private final ConstructionMaterialService constructionMaterialsService;
	private final ContainerStatusService containerStatusService;
	private final ConstructionSizeService constructionSizeService;

	@PostMapping("/storeTrailerMovement")
	@Operation(
			summary = "Store Trailer Movement Data",
			description = "Store the trailer movement data."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "Trailer movement data stored successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String storeTrailerMovementData(@RequestBody TrailerMovementDTO requestData) {
		try {
			trailerMovementService.storeTrailerMovement(requestData.getMovementType());
			return "Trailer movement data stored successfully!";
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error storing trailer movement: " + e.getMessage(), e);
		}
	}

	@PostMapping("/storeConstructionMaterials")
	@Operation(
			summary = "Store Construction Materials Data",
			description = "Store construction materials data."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "Construction materials data stored successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String storeConstructionMaterialsData(@RequestBody ConstructionMaterialsDTO requestData) {
		try {
			constructionMaterialsService.storeConstructionMaterials(requestData.getConstructionMaterials());
			return "Construction materials data stored successfully!";
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error storing construction materials: " + e.getMessage(), e);
		}
	}

	@PostMapping("/storeContainerStatus")
	@Operation(
			summary = "Store Container Status Data",
			description = "Store the container status data."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "Container status data stored successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String storeContainerStatusData(@RequestBody ContainerStatusDTO requestData) {
		try {
			containerStatusService.storeContainerStatus(requestData.getContainerStatus());
			return "Container status data stored successfully!";
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error storing container status: " + e.getMessage(), e);
		}
	}

	@PostMapping("/storeConstructionSizes")
	@Operation(
			summary = "Store Construction Size Data",
			description = "Store construction size data."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "Construction size data stored successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String storeConstructionSizes(@RequestBody ConstructionSizeDTO requestData) {
		try {
			constructionSizeService.saveConstructionSize(requestData.getConstructionSize());
			return "Construction size data stored successfully!";
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error storing construction size: " + e.getMessage(), e);
		}
	}

	@GetMapping("/trailerMovements")
	@Operation(
			summary = "Get All Trailer Movements",
			description = "Fetch the list of all trailer movements."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Trailer movements retrieved successfully",
			content = @Content(schema = @Schema(implementation = TrailerMovementDTO.class))
	)
	public List<TrailerMovementDTO> getAllTrailerMovements() {
		try {
			return trailerMovementService.getAllTrailerMovements();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving trailer movements: " + e.getMessage(), e);
		}
	}

	@GetMapping("/constructionMaterials")
	@Operation(
			summary = "Get All Construction Materials",
			description = "Fetch the list of all construction materials."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Construction materials retrieved successfully",
			content = @Content(schema = @Schema(implementation = ConstructionMaterialsDTO.class))
	)
	public List<ConstructionMaterialsDTO> getAllConstructionMaterials() {
		try {
			return constructionMaterialsService.getAllConstructionMaterials();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving construction materials: " + e.getMessage(), e);
		}
	}

	@GetMapping("/containerStatuses")
	@Operation(
			summary = "Get All Container Statuses",
			description = "Fetch the list of all container statuses."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container statuses retrieved successfully",
			content = @Content(schema = @Schema(implementation = ContainerStatusDTO.class))
	)
	public List<ContainerStatusDTO> getAllContainerStatuses() {
		try {
			return containerStatusService.getAllContainerStatuses();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving container statuses: " + e.getMessage(), e);
		}
	}

	@GetMapping("/constructionSizes")
	@Operation(
			summary = "Get All Construction Sizes",
			description = "Fetch the list of all construction sizes."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Construction sizes retrieved successfully",
			content = @Content(schema = @Schema(implementation = ConstructionSizeDTO.class))
	)
	public List<ConstructionSizeDTO> getAllConstructionSizes() {
		try {
			return constructionSizeService.getAllConstructionSizes();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving construction sizes: " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/containerStatus/{id}")
	@Operation(
			summary = "Delete Container Status",
			description = "Delete a container status by ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container status deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String deleteContainerStatus(@PathVariable Long id) {
		try {
			containerStatusService.deleteContainerStatusById(id);
			return "Container status deleted successfully!";
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Container status not found: " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/constructionMaterial/{id}")
	@Operation(
			summary = "Delete Construction Material",
			description = "Delete a construction material by ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Construction material deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String deleteConstructionMaterial(@PathVariable Long id) {
		try {
			constructionMaterialsService.deleteConstructionMaterialById(id);
			return "Construction material deleted successfully!";
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction material not found: " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/trailerMovements/{id}")
	@Operation(
			summary = "Delete Trailer Movement",
			description = "Delete a trailer movement by ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Trailer movement deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String deleteTrailerMovements(@PathVariable Long id) {
		try {
			return trailerMovementService.deleteTrailerMovementById(id);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Trailer movement not found: " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/constructionSize/{id}")
	@Operation(
			summary = "Delete Construction Size",
			description = "Delete a construction size by ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Construction size deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String deleteConstructionSize(@PathVariable Long id) {
		try {
			constructionSizeService.deleteConstructionSizeById(id);
			return "Construction size deleted successfully!";
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Construction size not found: " + e.getMessage(), e);
		}
	}
}
