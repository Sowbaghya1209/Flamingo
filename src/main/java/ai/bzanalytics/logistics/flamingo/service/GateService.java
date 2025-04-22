package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.GateDTO;

import java.util.List;

public interface GateService {

    void saveGate(GateDTO gateDTO);

    List<GateDTO> getAllGates();

    GateDTO getGateById(Long id);

    void updateGate(Long id, GateDTO gateDTO);

    void deleteGate(Long id);
}
