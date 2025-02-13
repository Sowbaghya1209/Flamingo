package ai.bzanalytics.logistics.flamingo.service;


import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.GateOut;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.GateOutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.Optional;


@Service
@RequiredArgsConstructor
public class GateOutServiceImpl implements GateOutService {


	final private ContainerRepository containerRepository;


	final private GateOutRepository gateOutRepository;


	public String saveGateOutData(GateOutDTO gateOutDTO) {
		Optional<Container> optionalContainer = containerRepository
				.findByContainerId(gateOutDTO.getContainerDTO().getContainerId());
		if (optionalContainer.isEmpty()) {
			return "Error: Container not found!";
		}
		Container container = optionalContainer.get();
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
				.build();
		gateOutRepository.save(gateOut);


		return "GateOut data saved successfully!";
	}


}
