package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/api/containers")
@RequiredArgsConstructor
public class AddContainerController {

	private final ContainerService containerService;

	@PostMapping("/add")
	public String addContainer(@RequestBody ContainerDTO containerDTO) {
		return containerService.addContainer(containerDTO);
	}

	@GetMapping
	public List<ContainerDTO> getAllContainers() {
		return containerService.getAllContainers();
	}

	@GetMapping("/{id}")
	public ContainerDTO getContainerById(@PathVariable String id) {
		return containerService.getContainerById(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Container not found"));
	}

}