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
import java.util.stream.Collectors;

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
	public List<GateInDTO> getAllGateInDetails() {
		List<GateIn> gateIns = gateInRepository.findAll();

		if (gateIns.isEmpty()) {
			throw new NotFoundException("No GateIn records found.");
		}

		return gateIns.stream().map(this::mapToGateInDTO).collect(Collectors.toList());
	}
	public GateInDTO getGateInById(Long id) {
		GateIn gateIn = gateInRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("GateIn record with ID " + id + " not found"));

		return mapToGateInDTO(gateIn);
	}
	private GateInDTO mapToGateInDTO(GateIn gateIn) {

		List<ContainerDTO> containerDTOList = new ArrayList<>();
		for (Container container : gateIn.getContainerList()) {
			ContainerDTO containerDTO = ContainerDTO.builder()
					.containerId(container.getContainerId())
					.build();

			containerDTOList.add(containerDTO);
		}
		return GateInDTO.builder()
				.id(gateIn.getId())
				.vesselName(gateIn.getVesselName())
				.voyageNumber(gateIn.getVoyageNumber())
				.gateInDate(gateIn.getGateInDate())
				.consignee(gateIn.getConsignee())
				.blDate(gateIn.getBlDate())
				.cargo1(gateIn.getCargo1())
				.remark1(gateIn.getRemark1())
				.cargo2(gateIn.getCargo2())
				.remark2(gateIn.getRemark2())
				.inPass(gateIn.getInPass())
				.doNo(gateIn.getDoNo())
				.validity(gateIn.getValidity())
				.doDate(gateIn.getDoDate())
				.transporter(gateIn.getTransporter())
				.trailerNo(gateIn.getTrailerNo())
				.driverName(gateIn.getDriverName())
				.driverContact(gateIn.getDriverContact())
				.time(gateIn.getTime())
				.movement(gateIn.getMovement())
				.destuffArea(gateIn.getDestuffArea())
				.shipperName(gateIn.getShipperName())
				.remark(gateIn.getRemark())
				.offHireParty(gateIn.getOffHireParty())
				.acceptanceNo(gateIn.getAcceptanceNo())
				.billing(gateIn.getBilling())
				.dppLimit(gateIn.getDppLimit())
				.prevOnHireDt(gateIn.getPrevOnHireDt())
				.prevOnHireLoc(gateIn.getPrevOnHireLoc())
				.containerDTOList(containerDTOList)
				.build();
	}



	public void updateGateIn(Long id, GateInDTO gateInDTO) {
		GateIn existingGateIn = gateInRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("GateIn record with ID " + id + " not found"));
		List<Container> containers = new ArrayList<>();

		for (ContainerDTO containerDTO : gateInDTO.getContainerDTOList()) {
			Container container = containerRepository.findByContainerId(containerDTO.getContainerId())
					.orElseThrow(() -> new NotFoundException("Container with ID " + containerDTO.getContainerId() + " not found"));
			containers.add(container);
		}

		existingGateIn.setContainerList(containers);
		existingGateIn.setVesselName(gateInDTO.getVesselName());
		existingGateIn.setVoyageNumber(gateInDTO.getVoyageNumber());
		existingGateIn.setGateInDate(gateInDTO.getGateInDate());
		existingGateIn.setConsignee(gateInDTO.getConsignee());
		existingGateIn.setBlDate(gateInDTO.getBlDate());
		existingGateIn.setCargo1(gateInDTO.getCargo1());
		existingGateIn.setRemark1(gateInDTO.getRemark1());
		existingGateIn.setCargo2(gateInDTO.getCargo2());
		existingGateIn.setRemark2(gateInDTO.getRemark2());
		existingGateIn.setInPass(gateInDTO.getInPass());
		existingGateIn.setDoNo(gateInDTO.getDoNo());
		existingGateIn.setValidity(gateInDTO.getValidity());
		existingGateIn.setDoDate(gateInDTO.getDoDate());
		existingGateIn.setTransporter(gateInDTO.getTransporter());
		existingGateIn.setTrailerNo(gateInDTO.getTrailerNo());
		existingGateIn.setDriverName(gateInDTO.getDriverName());
		existingGateIn.setDriverContact(gateInDTO.getDriverContact());
		existingGateIn.setTime(gateInDTO.getTime());
		existingGateIn.setMovement(gateInDTO.getMovement());
		existingGateIn.setDestuffArea(gateInDTO.getDestuffArea());
		existingGateIn.setShipperName(gateInDTO.getShipperName());
		existingGateIn.setRemark(gateInDTO.getRemark());
		existingGateIn.setOffHireParty(gateInDTO.getOffHireParty());
		existingGateIn.setAcceptanceNo(gateInDTO.getAcceptanceNo());
		existingGateIn.setBilling(gateInDTO.getBilling());
		existingGateIn.setDppLimit(gateInDTO.getDppLimit());
		existingGateIn.setPrevOnHireDt(gateInDTO.getPrevOnHireDt());
		existingGateIn.setPrevOnHireLoc(gateInDTO.getPrevOnHireLoc());

		gateInRepository.save(existingGateIn);
	}

	public void deleteGateIn(Long id) {
		GateIn gateIn = gateInRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("GateIn record with ID " + id + " not found"));

		gateInRepository.delete(gateIn);
	}



}
