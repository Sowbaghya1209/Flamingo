package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.GateInDTO;
import ai.bzanalytics.logistics.flamingo.service.GateInService;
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

import java.util.List;

@Log4j2
@RestController
@RequestMapping("/api/V1/gatein")
@Tag(name = "GateIn-v1", description = "GateIn Operations")
@RequiredArgsConstructor
public class GateInController {

	private final GateInService gateInService;

	@PostMapping("/save")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(
			summary = "Save GateIn Data",
			description = "Save the gate in data for a container."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "GateIn data saved successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String saveGateInData(@RequestBody GateInDTO gateInDTO) {
		try {
			gateInService.saveGateIn(gateInDTO);
			return "GateIn saved successfully!";
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error saving gate in data: " + e.getMessage(), e);
		}
	}

	@GetMapping("/{id}")
	@Operation(
			summary = "Get GateIn by ID",
			description = "Fetch GateIn details based on its ID."
	)
	@ApiResponse(
			responseCode = "200",
			description = "GateIn details fetched successfully",
			content = @Content(schema = @Schema(implementation = GateInDTO.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "GateIn record not found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public GateInDTO getGateInById(@PathVariable Long id) {
		try {
			return gateInService.getGateInById(id);
		} catch (Exception e) {
			log.error("Error fetching GateIn data for ID {}: ", id, e);
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,
					"GateIn record with ID " + id + " not found", e);
		}
	}
	@GetMapping
	@Operation(
			summary = "Get GateIn by ID",
			description = "Fetch GateIn details based on its ID."
	)
	@ApiResponse(
			responseCode = "200",
			description = "GateIn details fetched successfully",
			content = @Content(schema = @Schema(implementation = GateInDTO.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "GateIn record not found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public List<GateInDTO>  getAllGateIn() {
		try {
			return gateInService.getAllGateInDetails();
		} catch (Exception e) {

			throw new ResponseStatusException(HttpStatus.NOT_FOUND,
					"GateIn record not found", e);
		}
	}

}
