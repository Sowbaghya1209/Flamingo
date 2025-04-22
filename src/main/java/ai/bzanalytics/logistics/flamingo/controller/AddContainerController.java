package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerMovementDto;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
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
import java.util.Map;

@Tag(name = "Container-v1", description = "Operations related to containers")
@RestController
@RequestMapping("/api/V1/containers")
@RequiredArgsConstructor
@CrossOrigin
public class AddContainerController {

	private final ContainerService containerService;

	@PostMapping("/add")
	@Operation(
			summary = "Add a new Container",
			description = "Add a new container to the system."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "Container added successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String addContainer(@RequestBody ContainerDTO containerDTO) {
		try {
			return containerService.addContainer(containerDTO);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error adding container: " + e.getMessage(), e);
		}
	}

	@GetMapping
	@Operation(
			summary = "Get All Containers",
			description = "Fetch all containers from the system."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "List of all containers retrieved successfully",
			content = @Content(schema = @Schema(implementation = ContainerDTO.class))
	)
	public List<ContainerDTO> getAllContainers() {
		try {
			return containerService.getAllContainers();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving containers: " + e.getMessage(), e);
		}
	}

	@GetMapping("/{id}")
	@Operation(
			summary = "Get Container by ID",
			description = "Fetch the details of a specific container based on its ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container retrieved successfully",
			content = @Content(schema = @Schema(implementation = ContainerDTO.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "Container not found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public ContainerDTO getContainerById(@PathVariable Long id) {
		try {
			return containerService.getContainerById(id)
					.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Container not found"));
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving container: " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/{id}")
	@Operation(
			summary = "Delete Container by ID",
			description = "Delete a specific container from the system if not in use by any booking or gate records."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	@ApiResponse(
			responseCode = "400",
			description = "Container is in use and cannot be deleted",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "Container not found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public void deleteContainerById(@PathVariable Long id) {
		try {
			containerService.deleteContainer(id);
		} catch (ResponseStatusException e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Container not found");
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error deleting container: " + e.getMessage(), e);
		}
	}

	@PutMapping("/{id}")
	@Operation(
			summary = "Update an existing Container",
			description = "Update the details of a specific container based on its ID."
	)
	@ApiResponse(
			responseCode = "200",
			description = "Container updated successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	@ApiResponse(
			responseCode = "400",
			description = "Error updating container",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "Container not found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String updateContainer(@PathVariable Long id, @RequestBody ContainerDTO containerDTO) {
		try {
			return containerService.updateContainer(id, containerDTO);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error updating container: " + e.getMessage(), e);
		}
	}

	@GetMapping("/search")
	@Operation(
			summary = "Search containers by partial ID",
			description = "Search containers based on a partial match of the container ID."
	)
	@ApiResponse(
			responseCode = "200",
			description = "Containers matching search criteria found",
			content = @Content(schema = @Schema(implementation = List.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "No containers found matching search criteria",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public List<ContainerDTO> searchContainers(@RequestParam String query) {
		try {
			return containerService.searchContainersById(query);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Error searching container: " + e.getMessage(), e);
		}
	}

	@GetMapping("/summary")
	@Operation(
			summary = "Get Container Summary",
			description = "Returns total number of containers, number of available containers, and number of containers in transit."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container summary fetched successfully",
			content = @Content(schema = @Schema(implementation = Map.class))
	)
	public Object getContainerSummary() {
		try {
			return containerService.getContainerStats();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to fetch container summary: " + e.getMessage(), e);
		}
	}
	@GetMapping("/movements")
	@Operation(
			summary = "Get Container Movement Details",
			description = "Fetch movement details of all containers."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container movement details retrieved successfully",
			content = @Content(schema = @Schema(implementation = ContainerMovementDto.class))
	)
	@ApiResponse(
			responseCode = "500",
			description = "Internal server error",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public List<ContainerMovementDto> getContainerMovements() {
		try {
			return containerService.getContainerMovements();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving container movements: " + e.getMessage(), e);
		}
	}


}


