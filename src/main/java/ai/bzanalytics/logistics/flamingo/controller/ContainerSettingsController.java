package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDamageTypeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerGradeDTO;
import ai.bzanalytics.logistics.flamingo.dto.ContainerMoveTypeDTO;
import ai.bzanalytics.logistics.flamingo.model.ContainerDamageType;
import ai.bzanalytics.logistics.flamingo.model.ContainerGrade;
import ai.bzanalytics.logistics.flamingo.model.ContainerMoveType;
import ai.bzanalytics.logistics.flamingo.service.ContainerSettingServiceImpl;
import ai.bzanalytics.logistics.flamingo.service.ContainerSettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/container/setting")
public class ContainerSettingsController {

	@Autowired
	private ContainerSettingsService containerService;

	@GetMapping("/grades")
	public List<ContainerGradeDTO> getAllContainerGrades() {
		return containerService.getAllContainerGrades();
	}

	@GetMapping("/damage-types")
	public List<ContainerDamageTypeDTO> getAllContainerDamageTypes() {
		return containerService.getAllContainerDamageTypes();
	}

	@GetMapping("/move-types")
	public List<ContainerMoveTypeDTO> getAllContainerMoveTypes() {
		return containerService.getAllContainerMoveTypes();
	}

	// Save a container grade
	@PostMapping("/grades")
	public String saveContainerGrade(@RequestBody ContainerGradeDTO containerGradeDTO) {
		return containerService.saveContainerGrade(containerGradeDTO);
	}

	// Save a container damage type
	@PostMapping("/damage-types")
	public String saveContainerDamageType(@RequestBody ContainerDamageTypeDTO containerDamageTypeDto) {
		return containerService.saveContainerDamageType(containerDamageTypeDto);
	}

	// Save a container move type
	@PostMapping("/move-types")
	public String saveContainerMoveType(@RequestBody ContainerMoveTypeDTO containerMoveTypeDto) {
		return containerService.saveContainerMoveType(containerMoveTypeDto);
	}

	// Delete a container grade by ID
	@DeleteMapping("/grades/{id}")
	public String deleteContainerGrade(@PathVariable Long id) {
		return containerService.deleteContainerGradeById(id);
	}

	// Delete a container damage type by ID
	@DeleteMapping("/damage-types/{id}")
	public String deleteContainerDamageType(@PathVariable Long id) {
		return containerService.deleteContainerDamageTypeById(id);
	}

	// Delete a container move type by ID
	@DeleteMapping("/move-types/{id}")
	public String deleteContainerMoveType(@PathVariable Long id) {
		return containerService.deleteContainerMoveTypeById(id);
	}

}