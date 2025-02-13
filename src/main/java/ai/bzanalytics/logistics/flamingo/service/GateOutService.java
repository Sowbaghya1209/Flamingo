package ai.bzanalytics.logistics.flamingo.service;


import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;


import java.util.Optional;


public interface GateOutService {


	public String saveGateOutData(GateOutDTO gateOutDTO);


}
