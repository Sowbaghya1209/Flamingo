package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateInDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.GateIn;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.GateInRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GateInServiceImpl implements GateInService {

	private final GateInRepository gateInRepository;

	private final ContainerRepository containerRepository;

	public void saveGateIn(GateInDTO gateInDTO) {
		List<Container> containers = new ArrayList<>();
		for (ContainerDTO containerDTO : gateInDTO.getContainerDTOList()) {
			Container container = containerRepository.findByContainerId(containerDTO.getContainerId())
					.orElseThrow(() -> new NotFoundException("Container with ID " + containerDTO.getContainerId() + " not found"));
			containers.add(container);
		}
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
			.containerList(containers)
			.build();

		gateInRepository.save(gateIn);
	}

}
