package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.GateInDTO;

import java.util.List;

public interface GateInService {

	public void saveGateIn(GateInDTO gateInDTO);
	public List<GateInDTO> getAllGateInDetails();
	public GateInDTO getGateInById(Long id);
	public void deleteGateIn(Long id);
	public void updateGateIn(Long id, GateInDTO gateInDTO);

}
