package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.configuration.SwaggerErrorResponses;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDamageTypeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerGradeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerMoveTypeDTO;
import ai.bzanalytics.logistics.flamingo.service.ContainerSettingsService;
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
@RequestMapping("/api/V1/container/setting")
@Tag(name = "ContainerSettings-v1", description = "Container Settings Operations")
@RequiredArgsConstructor
@CrossOrigin
public class ContainerSettingsController {

	private final ContainerSettingsService containerService;

	@GetMapping("/grades")
	@Operation(
			summary = "Get All Container Grades",
			description = "Fetch the list of all container grades."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container grades retrieved successfully",
			content = @Content(schema = @Schema(implementation = ContainerGradeDTO.class))
	)
	public List<ContainerGradeDTO> getAllContainerGrades() {
		try {
			return containerService.getAllContainerGrades();
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving construction grades: " + e.getMessage(), e);
		}
	}

	@GetMapping("/damage-types")
	@Operation(
			summary = "Get All Container Damage Types",
			description = "Fetch the list of all container damage types."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container damage types retrieved successfully",
			content = @Content(schema = @Schema(implementation = ContainerDamageTypeDTO.class))
	)
	public List<ContainerDamageTypeDTO> getAllContainerDamageTypes() {
		try {
			return containerService.getAllContainerDamageTypes();
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving construction damage types: " + e.getMessage(), e);
		}
	}

	@GetMapping("/move-types")
	@Operation(
			summary = "Get All Container Move Types",
			description = "Fetch the list of all container move types."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container move types retrieved successfully",
			content = @Content(schema = @Schema(implementation = ContainerMoveTypeDTO.class))
	)
	public List<ContainerMoveTypeDTO> getAllContainerMoveTypes() {
		try {
			return containerService.getAllContainerMoveTypes();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error retrieving construction move types: " + e.getMessage(), e);
		}
	}

	@PostMapping("/grades")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(
			summary = "Save Container Grade",
			description = "Save a new container grade."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "Container grade saved successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String saveContainerGrade(@RequestBody ContainerGradeDTO containerGradeDTO) {
		try {
			return containerService.saveContainerGrade(containerGradeDTO);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error saving container grade: " + e.getMessage(), e);
		}
	}

	@PostMapping("/damage-types")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(
			summary = "Save Container Damage Type",
			description = "Save a new container damage type."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "Container damage type saved successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String saveContainerDamageType(@RequestBody ContainerDamageTypeDTO containerDamageTypeDto) {
		try {
			return containerService.saveContainerDamageType(containerDamageTypeDto);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error saving container damage type: " + e.getMessage(), e);
		}
	}

	@PostMapping("/move-types")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(
			summary = "Save Container Move Type",
			description = "Save a new container move type."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "201",
			description = "Container move type saved successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public String saveContainerMoveType(@RequestBody ContainerMoveTypeDTO containerMoveTypeDto) {
		try {
			return containerService.saveContainerMoveType(containerMoveTypeDto);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error saving container move type: " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/grades/{id}")
	@Operation(
			summary = "Delete Container Grade",
			description = "Delete a container grade by ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container grade deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public Object deleteContainerGrade(@PathVariable Long id) {
		try {
			return containerService.deleteContainerGradeById(id);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error deleting container grade: " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/damage-types/{id}")
	@Operation(
			summary = "Delete Container Damage Type",
			description = "Delete a container damage type by ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container damage type deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public Object deleteContainerDamageType(@PathVariable Long id) {
		try {
			return containerService.deleteContainerDamageTypeById(id);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error deleting container damage type: " + e.getMessage(), e);
		}
	}

	@DeleteMapping("/move-types/{id}")
	@Operation(
			summary = "Delete Container Move Type",
			description = "Delete a container move type by ID."
	)
	@SwaggerErrorResponses
	@ApiResponse(
			responseCode = "200",
			description = "Container move type deleted successfully",
			content = @Content(schema = @Schema(implementation = String.class))
	)
	public Object deleteContainerMoveType(@PathVariable Long id) {
		try {
			return containerService.deleteContainerMoveTypeById(id);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Error deleting container move type: " + e.getMessage(), e);
		}
	}
}
