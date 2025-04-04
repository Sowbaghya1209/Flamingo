package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.service.GateOutService;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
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
	@ApiResponse(
			responseCode = "201",
			description = "GateOut data saved successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String saveGateOutData(@RequestBody GateOutDTO gateOutDTO) {
		try {
			return gateOutService.saveGateOutData(gateOutDTO);
		} catch (Exception e) {
			log.error("Error saving gate out data: ", e);
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error saving gate out data: " + e.getMessage(), e);
		}
	}

	@GetMapping("/{id}")
	@Operation(
			summary = "Get GateOut by ID",
			description = "Fetch the gate out details based on gate out ID."
	)
	@ApiResponse(
			responseCode = "200",
			description = "GateOut retrieved successfully",
			content = @Content(schema = @Schema(implementation = GateOutDTO.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "GateOut not found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public GateOutDTO getGateOutById(@PathVariable Long id) {
		try {
			return gateOutService.getGateOutById(id);
		} catch (Exception e) {
			log.error("Error fetching GateOut with ID {}: ", id, e);
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,
					"GateOut with ID " + id + " not found");
		}
	}

	@GetMapping("/all")
	@Operation(
			summary = "Get All GateOuts",
			description = "Fetch all gate out details."
	)
	@ApiResponse(
			responseCode = "200",
			description = "All GateOut data retrieved successfully",
			content = @Content(schema = @Schema(implementation = GateOutDTO.class))
	)
	public List<GateOutDTO> getAllGateOuts() {
		try {
			return gateOutService.getAllGateOuts();
		} catch (Exception e) {
			log.error("Error fetching all GateOut data: ", e);
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error fetching all GateOut data: " + e.getMessage(), e);
		}
	}
}
