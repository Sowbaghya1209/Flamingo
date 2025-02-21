package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.GateInDTO;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.GateIn;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.GateInRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GateInServiceImpl implements GateInService {

	private final GateInRepository gateInRepository;

	private final ContainerRepository containerRepository;

	public void saveGateIn(GateInDTO gateInDTO) {
		Container container = containerRepository.findByContainerId(gateInDTO.getContainerDTO().getContainerId())
			.orElseThrow(() -> new RuntimeException("Container not found"));

		GateIn gateIn = GateIn.builder()
			.vesselName(gateInDTO.getVesselName())
			.voyageNumber(gateInDTO.getVoyageNumber())
			.gateInDate(gateInDTO.getGateInDate())
			.consignee(gateInDTO.getConsignee())
			.blDate(gateInDTO.getBlDate())
			.cargo1(gateInDTO.getCargo1())
			.remark1(gateInDTO.getRemark1())
			.cargo2(gateInDTO.getCargo2())
			.remark2(gateInDTO.getRemark2())
			.inPass(gateInDTO.getInPass())
			.doNo(gateInDTO.getDoNo())
			.validity(gateInDTO.getValidity())
			.doDate(gateInDTO.getDoDate())
			.transporter(gateInDTO.getTransporter())
			.trailerNo(gateInDTO.getTrailerNo())
			.driverName(gateInDTO.getDriverName())
			.driverContact(gateInDTO.getDriverContact())
			.time(gateInDTO.getTime())
			.movement(gateInDTO.getMovement())
			.destuffArea(gateInDTO.getDestuffArea())
			.shipperName(gateInDTO.getShipperName())
			.remark(gateInDTO.getRemark())
			.offHireParty(gateInDTO.getOffHireParty())
			.acceptanceNo(gateInDTO.getAcceptanceNo())
			.billing(gateInDTO.getBilling())
			.dppLimit(gateInDTO.getDppLimit())
			.prevOnHireDt(gateInDTO.getPrevOnHireDt())
			.prevOnHireLoc(gateInDTO.getPrevOnHireLoc())
			.container(container) // Associate with the container
			.build();

		gateInRepository.save(gateIn);
	}

}
