package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.GateInDTO;
import ai.bzanalytics.logistics.flamingo.service.GateInService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gatein")
@RequiredArgsConstructor
public class GateInController {

	final private GateInService gateInService;

	// POST endpoint to save GateIn data
	@PostMapping("/add")
	public String saveGateIn(@RequestBody GateInDTO gateInDTO) {
		gateInService.saveGateIn(gateInDTO);
		return "GateIn saved successfully!";
	}

}
