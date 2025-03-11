package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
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

@Tag(name = "Container-v1", description = "Operations related to containers")
@RestController
@RequestMapping("/api/V1/containers")
@RequiredArgsConstructor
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
	public ContainerDTO getContainerById(@PathVariable String id) {
		try {
			return containerService.getContainerById(id)
					.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Container not found"));
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving container: " + e.getMessage(), e);
		}
	}
}
