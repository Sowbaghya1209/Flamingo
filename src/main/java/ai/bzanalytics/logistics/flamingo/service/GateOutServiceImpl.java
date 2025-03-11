package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.GateOut;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.GateOutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GateOutServiceImpl implements GateOutService {

	private final ContainerRepository containerRepository;

	private final GateOutRepository gateOutRepository;

	public String saveGateOutData(GateOutDTO gateOutDTO) {
		List<Container> containers = new ArrayList<>();
		for (ContainerDTO containerDTO : gateOutDTO.getContainerDTOList()) {
			Container container = containerRepository.findByContainerId(containerDTO.getContainerId())
					.orElseThrow(() -> new NotFoundException("Container with ID " + containerDTO.getContainerId() + " not found"));
			containers.add(container);
		}
		GateOut gateOut = GateOut.builder()
			.containerList(containers)
			.vesselName(gateOutDTO.getVesselName())
			.voyageNumber(gateOutDTO.getVoyageNumber())
			.gateOutDate(gateOutDTO.getGateOutDate())
			.stuffing(gateOutDTO.getStuffing())
			.temp(gateOutDTO.getTemp())
			.status(gateOutDTO.getStatus())
			.outPass(gateOutDTO.getOutPass())
			.bookingNo(gateOutDTO.getBookingNo())
			.doValidity(gateOutDTO.getDoValidity())
			.shipperReleaseNo(gateOutDTO.getShipperReleaseNo())
			.transporter(gateOutDTO.getTransporter())
			.trailerNo(gateOutDTO.getTrailerNo())
			.driverName(gateOutDTO.getDriverName())
			.driverContact(gateOutDTO.getDriverContact())
			.outTime(gateOutDTO.getOutTime())
			.movement(gateOutDTO.getMovement())
			.remark(gateOutDTO.getRemark())
			.leasingReleaseNo(gateOutDTO.getLeasingReleaseNo())
			.onHireCustomer(gateOutDTO.getOnHireCustomer())
			.build();
		gateOutRepository.save(gateOut);

		return "GateOut data saved successfully!";
	}

}
