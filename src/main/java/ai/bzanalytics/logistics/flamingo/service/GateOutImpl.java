package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.GateOut;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.GateOutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GateOutImpl implements GateOutService {

	@Autowired
	private ContainerRepository containerRepository;

	@Autowired
	private GateOutRepository gateOutRepository;

	public String saveGateOutData(GateOutDTO gateOutDTO) {
		// Retrieve the container by container ID from the DTO
		Optional<Container> optionalContainer = containerRepository
			.findByContainerId(gateOutDTO.getContainerDTO().getContainerId());
		if (optionalContainer.isEmpty()) {
			return "Error: Container not found!";
		}

		Container container = optionalContainer.get();

		// Use the builder pattern to create a new GateOut object
		GateOut gateOut = GateOut.builder()
			.container(container)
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
			.build(); // Build the object using the builder pattern

		// Save the GateOut object to the database
		gateOutRepository.save(gateOut);

		return "GateOut data saved successfully!";
	}

}
