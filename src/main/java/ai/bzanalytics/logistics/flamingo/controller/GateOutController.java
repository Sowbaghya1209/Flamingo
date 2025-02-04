package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.service.ContainerService;
import ai.bzanalytics.logistics.flamingo.service.GateOutImpl;
import ai.bzanalytics.logistics.flamingo.service.GateOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gateout")
public class GateOutController {

	@Autowired
	private GateOutService gateOutService;

	@Autowired
	private ContainerService containerService;

	@PostMapping("/save")
	public String saveGateOutData(@RequestBody GateOutDTO gateOutDTO) {
		return gateOutService.saveGateOutData(gateOutDTO);
	}

	@GetMapping("/{id}")
	public ContainerDTO getContainerById(@PathVariable String id) {
		return containerService.getContainerById(id).orElseThrow(() -> new RuntimeException("Container not found"));
	}

}
