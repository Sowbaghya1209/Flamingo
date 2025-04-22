package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.GateDTO;
import ai.bzanalytics.logistics.flamingo.service.GateService;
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
@RequestMapping("/api/V1/gate")
@Tag(name = "Gate-v1", description = "Gate Operations")
@RequiredArgsConstructor
@CrossOrigin
public class GateController {

    private final GateService gateService;

    @PostMapping("/save")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Save Gate Data",
            description = "Save a new gate (in/out) record."
    )
    @SwaggerErrorResponses
    @ApiResponse(
            responseCode = "201",
            description = "Gate record saved successfully",
            content = @Content(schema = @Schema(implementation = String.class))
    )
    public String saveGate(@RequestBody GateDTO gateDTO) {
        try {
            gateService.saveGate(gateDTO);
            return "Gate data saved successfully!";
        } catch (Exception e) {
            log.error("Error saving Gate data: ", e);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error saving Gate data: " + e.getMessage(), e);
        }
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get Gate by ID",
            description = "Fetch gate record by its ID."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Gate record fetched successfully",
            content = @Content(schema = @Schema(implementation = GateDTO.class))
    )
    public GateDTO getGateById(@PathVariable Long id) {
        try {
            return gateService.getGateById(id);
        } catch (Exception e) {
            log.error("Error fetching Gate data for ID {}: ", id, e);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Gate record with ID " + id + " not found", e);
        }
    }

    @GetMapping
    @Operation(
            summary = "Get All Gate Records",
            description = "Fetch all gate (in/out) records."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Gate records fetched successfully",
            content = @Content(schema = @Schema(implementation = GateDTO.class))
    )
    public List<GateDTO> getAllGates() {
        try {
            return gateService.getAllGates();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "No Gate records found", e);
        }
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update Gate Data",
            description = "Update an existing gate record."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Gate record updated successfully",
            content = @Content(schema = @Schema(implementation = String.class))
    )
    public String updateGate(@PathVariable Long id, @RequestBody GateDTO gateDTO) {
        try {
            gateService.updateGate(id, gateDTO);
            return "Gate data updated successfully!";
        } catch (Exception e) {
            log.error("Error updating Gate data for ID {}: ", id, e);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Gate record not found for ID " + id, e);
        }
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete Gate Data",
            description = "Delete a gate record by ID."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Gate record deleted successfully",
            content = @Content(schema = @Schema(implementation = String.class))
    )
    public String deleteGate(@PathVariable Long id) {
        try {
            System.out.println("id"+id);
            gateService.deleteGate(id);
            return "Gate data deleted successfully!";
        } catch (Exception e) {
            log.error("Error deleting Gate data for ID {}: ", id, e);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Gate record not found for ID " + id, e);
        }
    }
}
