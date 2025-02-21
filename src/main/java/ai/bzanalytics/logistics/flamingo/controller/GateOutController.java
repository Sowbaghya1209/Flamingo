package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
import ai.bzanalytics.logistics.flamingo.service.GateOutService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/gateout")
@RequiredArgsConstructor
public class GateOutController {

	private final GateOutService gateOutService;

	private final ContainerService containerService;

	@PostMapping("/save")
	public String saveGateOutData(@RequestBody GateOutDTO gateOutDTO) {
		try {
			return gateOutService.saveGateOutData(gateOutDTO);
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error saving GateOut data: " + e.getMessage());
		}
	}

	@GetMapping("/{id}")
	public ContainerDTO getContainerById(@PathVariable String id) {
		try {
			return containerService.getContainerById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"Container with ID " + id + " not found"));
		}
		catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
		}
	}

}
