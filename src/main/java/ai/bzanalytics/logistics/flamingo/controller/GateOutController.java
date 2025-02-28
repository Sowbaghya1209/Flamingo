package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
import ai.bzanalytics.logistics.flamingo.service.GateOutService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Log4j2
@RestController
@RequestMapping("/api/V1/gateout")
@Tag(name = "GateOut-v1", description = "GateOut Operations")
@RequiredArgsConstructor
public class GateOutController {

	private final GateOutService gateOutService;
	private final ContainerService containerService;

	@PostMapping("/save")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(
			summary = "Save GateOut Data",
			description = "Save the gate out data for a container."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "GateOut data saved successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String saveGateOutData(@RequestBody GateOutDTO gateOutDTO) {
try {
	return gateOutService.saveGateOutData(gateOutDTO);
}
catch (Exception e) {
	throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
			"Error saving gateout data: " + e.getMessage(), e);
}

	}

	@GetMapping("/{id}")
	@Operation(
			summary = "Get Container by ID",
			description = "Fetch the container details based on container ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container retrieved successfully",
			content = @Content(schema = @Schema(implementation = ContainerDTO.class))
	)
	public ContainerDTO getContainerById(@PathVariable String id) {

			return containerService.getContainerById(id)
					.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
							"Container with ID " + id + " not found"));
	}
}
