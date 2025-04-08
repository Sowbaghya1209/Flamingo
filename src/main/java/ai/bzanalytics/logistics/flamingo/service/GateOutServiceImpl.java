package ai.bzanalytics.logistics.flamingo.service;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.GateIn;
import ai.bzanalytics.logistics.flamingo.model.GateOut;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.GateOutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

	public GateOutDTO getGateOutById(Long id) {
		GateOut gateOut = gateOutRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("GateOut with ID " + id + " not found"));
		return mapToGateOutDTO(gateOut);

	}

	public List<GateOutDTO> getAllGateOuts() {
		List<GateOut> gateOuts = gateOutRepository.findAll();
		List<GateOutDTO> gateOutDTOs = new ArrayList<>();
		for (GateOut gateOut : gateOuts) {
			gateOutDTOs.add(mapToGateOutDTO(gateOut));
		}
		return gateOutDTOs;
	}

	private GateOutDTO mapToGateOutDTO(GateOut gateOut) {

		List<ContainerDTO> containerDTOList = new ArrayList<>();
		for (Container container : gateOut.getContainerList()) {
			ContainerDTO containerDTO = ContainerDTO.builder()
					.containerId(container.getContainerId())
					.build();

			containerDTOList.add(containerDTO);
		}

		return GateOutDTO.builder()
				.id(gateOut.getId())
				.vesselName(gateOut.getVesselName())
				.voyageNumber(gateOut.getVoyageNumber())
				.gateOutDate(gateOut.getGateOutDate())
				.stuffing(gateOut.getStuffing())
				.temp(gateOut.getTemp())
				.status(gateOut.getStatus())
				.outPass(gateOut.getOutPass())
				.bookingNo(gateOut.getBookingNo())
				.doValidity(gateOut.getDoValidity())
				.shipperReleaseNo(gateOut.getShipperReleaseNo())
				.transporter(gateOut.getTransporter())
				.trailerNo(gateOut.getTrailerNo())
				.driverName(gateOut.getDriverName())
				.driverContact(gateOut.getDriverContact())
				.outTime(gateOut.getOutTime())
				.movement(gateOut.getMovement())
				.remark(gateOut.getRemark())
				.leasingReleaseNo(gateOut.getLeasingReleaseNo())
				.onHireCustomer(gateOut.getOnHireCustomer())
				.containerDTOList(containerDTOList)
				.build();
	}
	public String updateGateOut(Long id, GateOutDTO gateOutDTO) {
		GateOut existingGateOut = gateOutRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("GateOut with ID " + id + " not found"));
		List<Container> containers = new ArrayList<>();
		for (ContainerDTO containerDTO : gateOutDTO.getContainerDTOList()) {
			Container container = containerRepository.findByContainerId(containerDTO.getContainerId())
					.orElseThrow(() -> new NotFoundException("Container with ID " + containerDTO.getContainerId() + " not found"));
			containers.add(container);
		}
		existingGateOut.setContainerList(containers);
		existingGateOut.setVesselName(gateOutDTO.getVesselName());
		existingGateOut.setVoyageNumber(gateOutDTO.getVoyageNumber());
		existingGateOut.setGateOutDate(gateOutDTO.getGateOutDate());
		existingGateOut.setStuffing(gateOutDTO.getStuffing());
		existingGateOut.setTemp(gateOutDTO.getTemp());
		existingGateOut.setStatus(gateOutDTO.getStatus());
		existingGateOut.setOutPass(gateOutDTO.getOutPass());
		existingGateOut.setBookingNo(gateOutDTO.getBookingNo());
		existingGateOut.setDoValidity(gateOutDTO.getDoValidity());
		existingGateOut.setShipperReleaseNo(gateOutDTO.getShipperReleaseNo());
		existingGateOut.setTransporter(gateOutDTO.getTransporter());
		existingGateOut.setTrailerNo(gateOutDTO.getTrailerNo());
		existingGateOut.setDriverName(gateOutDTO.getDriverName());
		existingGateOut.setDriverContact(gateOutDTO.getDriverContact());
		existingGateOut.setOutTime(gateOutDTO.getOutTime());
		existingGateOut.setMovement(gateOutDTO.getMovement());
		existingGateOut.setRemark(gateOutDTO.getRemark());
		existingGateOut.setLeasingReleaseNo(gateOutDTO.getLeasingReleaseNo());
		existingGateOut.setOnHireCustomer(gateOutDTO.getOnHireCustomer());


		gateOutRepository.save(existingGateOut);
		return "GateOut data updated successfully!";
	}

	public String deleteGateOut(Long id) {
		GateOut existingGateOut = gateOutRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("GateOut with ID " + id + " not found"));
		gateOutRepository.delete(existingGateOut);
		return "GateOut data deleted successfully!";
	}

}

