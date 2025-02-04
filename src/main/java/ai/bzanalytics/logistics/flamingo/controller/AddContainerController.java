package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/containers")
public class AddContainerController {

	@Autowired
	private ContainerService containerService;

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
		return containerService.getContainerById(id).orElseThrow(() -> new RuntimeException("Container not found"));
	}

}