package ai.bzanalytics.logistics.flamingo.service;
import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.Gate;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.GateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GateServiceImpl implements GateService {

    private final GateRepository gateRepository;
    private final ContainerRepository containerRepository;
    private final ContainerService containerService;

    public void saveGate(GateDTO gateDTO) {
        List<Container> containers = new ArrayList<>();
        for (ContainerDTO containerDTO : gateDTO.getContainerDTOList()) {
            Container container = containerRepository.findByContainerId(containerDTO.getContainerId())
                    .orElseThrow(() -> new NotFoundException("Container with ID " + containerDTO.getContainerId() + " not found"));
            containers.add(container);
        }


        Gate gate = Gate.builder()
                .vesselName(gateDTO.getVesselName())
                .voyageNumber(gateDTO.getVoyageNumber())
                .gateInDate(gateDTO.getGateInDate())
                .gateOutDate(gateDTO.getGateOutDate())
                .time(gateDTO.getTime())
                .outTime(gateDTO.getOutTime())
                .movement(gateDTO.getMovement())
                .transporter(gateDTO.getTransporter())
                .trailerNo(gateDTO.getTrailerNo())
                .driverName(gateDTO.getDriverName())
                .driverContact(gateDTO.getDriverContact())
                .consignee(gateDTO.getConsignee())
                .blDate(gateDTO.getBlDate())
                .cargo1(gateDTO.getCargo1())
                .remark1(gateDTO.getRemark1())
                .cargo2(gateDTO.getCargo2())
                .remark2(gateDTO.getRemark2())
                .inPass(gateDTO.getInPass())
                .doNo(gateDTO.getDoNo())
                .doDate(gateDTO.getDoDate())
                .validity(gateDTO.getValidity())
                .destuffArea(gateDTO.getDestuffArea())
                .shipperName(gateDTO.getShipperName())
                .offHireParty(gateDTO.getOffHireParty())
                .acceptanceNo(gateDTO.getAcceptanceNo())
                .billing(gateDTO.getBilling())
                .dppLimit(gateDTO.getDppLimit())
                .prevOnHireDt(gateDTO.getPrevOnHireDt())
                .prevOnHireLoc(gateDTO.getPrevOnHireLoc())
                .stuffing(gateDTO.getStuffing())
                .temp(gateDTO.getTemp())
                .status(gateDTO.getStatus())
                .outPass(gateDTO.getOutPass())
                .bookingNo(gateDTO.getBookingNo())
                .doValidity(gateDTO.getDoValidity())
                .shipperReleaseNo(gateDTO.getShipperReleaseNo())
                .leasingReleaseNo(gateDTO.getLeasingReleaseNo())
                .onHireCustomer(gateDTO.getOnHireCustomer())
                .remark(gateDTO.getRemark())
                .containerList(containers)
                .build();

        gateRepository.save(gate);
    }

    public List<GateDTO> getAllGates() {
        List<Gate> gates = gateRepository.findAll();
        if (gates.isEmpty()) {
            throw new NotFoundException("No Gate records found.");
        }
        return gates.stream().map(this::mapToGateDTO).collect(Collectors.toList());
    }

    public GateDTO getGateById(Long id) {
        Gate gate = gateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Gate record with ID " + id + " not found"));
        return mapToGateDTO(gate);
    }

    private GateDTO mapToGateDTO(Gate gate) {
        List<ContainerDTO> containerDTOList = gate.getContainerList().stream()
                .map(containerService::mapToContainerDTO)
                .collect(Collectors.toList());

        return GateDTO.builder()
                .id(gate.getId())
                .vesselName(gate.getVesselName())
                .voyageNumber(gate.getVoyageNumber())
                .gateInDate(gate.getGateInDate())
                .gateOutDate(gate.getGateOutDate())
                .time(gate.getTime())
                .outTime(gate.getOutTime())
                .movement(gate.getMovement())
                .transporter(gate.getTransporter())
                .trailerNo(gate.getTrailerNo())
                .driverName(gate.getDriverName())
                .driverContact(gate.getDriverContact())
                .containerDTOList(containerDTOList)
                .consignee(gate.getConsignee())
                .blDate(gate.getBlDate())
                .cargo1(gate.getCargo1())
                .remark1(gate.getRemark1())
                .cargo2(gate.getCargo2())
                .remark2(gate.getRemark2())
                .inPass(gate.getInPass())
                .doNo(gate.getDoNo())
                .doDate(gate.getDoDate())
                .validity(gate.getValidity())
                .destuffArea(gate.getDestuffArea())
                .shipperName(gate.getShipperName())
                .offHireParty(gate.getOffHireParty())
                .acceptanceNo(gate.getAcceptanceNo())
                .billing(gate.getBilling())
                .dppLimit(gate.getDppLimit())
                .prevOnHireDt(gate.getPrevOnHireDt())
                .prevOnHireLoc(gate.getPrevOnHireLoc())
                .stuffing(gate.getStuffing())
                .temp(gate.getTemp())
                .status(gate.getStatus())
                .outPass(gate.getOutPass())
                .bookingNo(gate.getBookingNo())
                .doValidity(gate.getDoValidity())
                .shipperReleaseNo(gate.getShipperReleaseNo())
                .leasingReleaseNo(gate.getLeasingReleaseNo())
                .onHireCustomer(gate.getOnHireCustomer())
                .remark(gate.getRemark())
                .build();
    }

    public void updateGate(Long id, GateDTO gateDTO) {
        Gate existingGate = gateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Gate record with ID " + id + " not found"));

        List<Container> containers = new ArrayList<>();
        for (ContainerDTO containerDTO : gateDTO.getContainerDTOList()) {
            Container container = containerRepository.findByContainerId(containerDTO.getContainerId())
                    .orElseThrow(() -> new NotFoundException("Container with ID " + containerDTO.getContainerId() + " not found"));
            containers.add(container);
        }

        existingGate.setContainerList(containers);
        existingGate.setVesselName(gateDTO.getVesselName());
        existingGate.setVoyageNumber(gateDTO.getVoyageNumber());
        existingGate.setGateInDate(gateDTO.getGateInDate());
        existingGate.setGateOutDate(gateDTO.getGateOutDate());
        existingGate.setTime(gateDTO.getTime());
        existingGate.setOutTime(gateDTO.getOutTime());
        existingGate.setMovement(gateDTO.getMovement());
        existingGate.setTransporter(gateDTO.getTransporter());
        existingGate.setTrailerNo(gateDTO.getTrailerNo());
        existingGate.setDriverName(gateDTO.getDriverName());
        existingGate.setDriverContact(gateDTO.getDriverContact());
        existingGate.setConsignee(gateDTO.getConsignee());
        existingGate.setBlDate(gateDTO.getBlDate());
        existingGate.setCargo1(gateDTO.getCargo1());
        existingGate.setRemark1(gateDTO.getRemark1());
        existingGate.setCargo2(gateDTO.getCargo2());
        existingGate.setRemark2(gateDTO.getRemark2());
        existingGate.setInPass(gateDTO.getInPass());
        existingGate.setDoNo(gateDTO.getDoNo());
        existingGate.setDoDate(gateDTO.getDoDate());
        existingGate.setValidity(gateDTO.getValidity());
        existingGate.setDestuffArea(gateDTO.getDestuffArea());
        existingGate.setShipperName(gateDTO.getShipperName());
        existingGate.setOffHireParty(gateDTO.getOffHireParty());
        existingGate.setAcceptanceNo(gateDTO.getAcceptanceNo());
        existingGate.setBilling(gateDTO.getBilling());
        existingGate.setDppLimit(gateDTO.getDppLimit());
        existingGate.setPrevOnHireDt(gateDTO.getPrevOnHireDt());
        existingGate.setPrevOnHireLoc(gateDTO.getPrevOnHireLoc());
        existingGate.setStuffing(gateDTO.getStuffing());
        existingGate.setTemp(gateDTO.getTemp());
        existingGate.setStatus(gateDTO.getStatus());
        existingGate.setOutPass(gateDTO.getOutPass());
        existingGate.setBookingNo(gateDTO.getBookingNo());
        existingGate.setDoValidity(gateDTO.getDoValidity());
        existingGate.setShipperReleaseNo(gateDTO.getShipperReleaseNo());
        existingGate.setLeasingReleaseNo(gateDTO.getLeasingReleaseNo());
        existingGate.setOnHireCustomer(gateDTO.getOnHireCustomer());
        existingGate.setRemark(gateDTO.getRemark());

        gateRepository.save(existingGate);
    }

    public void deleteGate(Long id) {
        System.out.println("id"+id);
        Gate gate = gateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Gate record with ID " + id + " not found"));

        gateRepository.delete(gate);
    }
}
