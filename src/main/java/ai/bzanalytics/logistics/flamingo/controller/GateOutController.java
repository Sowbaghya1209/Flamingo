package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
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

import java.util.List;

@Log4j2
@RestController
@RequestMapping("/api/V1/gateout")
@Tag(name = "GateOut-v1", description = "GateOut Operations")
@RequiredArgsConstructor
@CrossOrigin
public class GateOutController {

	private final GateOutService gateOutService;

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
			gateOutService.saveGateOutData(gateOutDTO);
			return "GateOut saved successfully!";
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error saving gate out data: " + e.getMessage(), e);
		}
	}

	@GetMapping("/{id}")
	@Operation(
			summary = "Get GateOut by ID",
			description = "Fetch GateOut details based on its ID."
	)
	@ApiResponse(
			responseCode = "200",
			description = "GateOut details fetched successfully",
			content = @Content(schema = @Schema(implementation = GateOutDTO.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "GateOut record not found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public GateOutDTO getGateOutById(@PathVariable Long id) {
		try {
			return gateOutService.getGateOutById(id);
		} catch (Exception e) {
			log.error("Error fetching GateOut data for ID {}: ", id, e);
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,
					"GateOut record with ID " + id + " not found", e);
		}
	}

	@GetMapping
	@Operation(
			summary = "Get All GateOut Records",
			description = "Fetch all GateOut details."
	)
	@ApiResponse(
			responseCode = "200",
			description = "GateOut details fetched successfully",
			content = @Content(schema = @Schema(implementation = GateOutDTO.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "No GateOut records found",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public List<GateOutDTO> getAllGateOuts() {
		try {
			return gateOutService.getAllGateOuts();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,
					"No GateOut records found", e);
		}
	}

	@PutMapping("/{id}")
	@Operation(
			summary = "Update GateOut Data",
			description = "Update an existing GateOut record based on its ID."
	)
	@ApiResponse(
			responseCode = "200",
			description = "GateOut data updated successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "GateOut record not found for updating",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String updateGateOutData(@PathVariable Long id, @RequestBody GateOutDTO gateOutDTO) {
		try {
			gateOutService.updateGateOut(id, gateOutDTO);
			return "GateOut updated successfully!";
		} catch (Exception e) {
			log.error("Error updating GateOut data for ID {}: ", id, e);
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,
					"Error updating GateOut data for ID " ,e);
		}
	}

	@DeleteMapping("/{id}")
	@Operation(
			summary = "Delete GateOut Data",
			description = "Delete an existing GateOut record based on its ID."
	)
	@ApiResponse(
			responseCode = "200",
			description = "GateOut data deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	@ApiResponse(
			responseCode = "404",
			description = "GateOut record not found for deletion",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String deleteGateOutData(@PathVariable Long id) {
		try {
			gateOutService.deleteGateOut(id);
			return "GateOut deleted successfully!";
		} catch (Exception e) {
			log.error("Error deleting GateOut data for ID {}: ", id, e);
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,
					"Error deleting GateOut data for ID ", e);
		}
	}
}
