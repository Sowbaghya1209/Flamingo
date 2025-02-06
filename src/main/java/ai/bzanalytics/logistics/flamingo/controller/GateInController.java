package ai.bzanalytics.logistics.flamingo.controller;

import ai.bzanalytics.logistics.flamingo.dto.GateInDTO;
import ai.bzanalytics.logistics.flamingo.service.GateInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gatein")
public class GateInController {

	@Autowired
	private GateInService gateInService;

	// POST endpoint to save GateIn data
	@PostMapping("/add")
	public String saveGateIn(@RequestBody GateInDTO gateInDTO) {
		gateInService.saveGateIn(gateInDTO);
		return "GateIn saved successfully!";
	}

}
