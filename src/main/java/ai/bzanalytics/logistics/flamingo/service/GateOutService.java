package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateInDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;

import java.util.List;
import java.util.Optional;

public interface GateOutService {

	public String saveGateOutData(GateOutDTO gateOutDTO);
	public GateOutDTO getGateOutById(Long id);
	public List<GateOutDTO> getAllGateOuts();
	public String deleteGateOut(Long id);
	public String updateGateOut(Long id, GateOutDTO gateOutDTO);

}
