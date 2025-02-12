package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
import ai.bzanalytics.logistics.flamingo.service.GateOutService;
import org.springframework.http.HttpStatus;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/gateout")
@RequiredArgsConstructor
public class GateOutController {

	final private GateOutService gateOutService;

	final private ContainerService containerService;

	@PostMapping("/save")
	public String saveGateOutData(@RequestBody GateOutDTO gateOutDTO) {
		return gateOutService.saveGateOutData(gateOutDTO);
	}

	@GetMapping("/{id}")
	public ContainerDTO getContainerById(@PathVariable String id) {
		return containerService.getContainerById(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Container not found"));
	}

}