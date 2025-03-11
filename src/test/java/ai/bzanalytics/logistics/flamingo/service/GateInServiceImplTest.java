package ai.bzanalytics.logistics.flamingo.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateInDTO;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.GateIn;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.GateInRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class GateInServiceImplTest {

	@Mock
	private GateInRepository gateInRepository;

	@Mock
	private ContainerRepository containerRepository;

	@InjectMocks
	private GateInServiceImpl gateInService;

	private GateInDTO gateInDTO;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		ContainerDTO dto = new ContainerDTO();
		dto.setContainerId("c123");

		ContainerDTO containerDTO1 = new ContainerDTO();
		containerDTO1.setContainerId("c123");

		ContainerDTO containerDTO2 = new ContainerDTO();
		containerDTO2.setContainerId("c124");

		List<ContainerDTO> containerDTOList = new ArrayList<>();
		containerDTOList.add(containerDTO1);
		containerDTOList.add(containerDTO2);


		gateInDTO = GateInDTO.builder()
			.vesselName("Vessel123")
			.voyageNumber("V123")
			.gateInDate(LocalDate.now())
			.consignee("Consignee A")
			.blDate(LocalDate.now())
			.cargo1("Cargo1")
			.remark1("Remark1")
			.cargo2("Cargo2")
			.remark2("Remark2")
			.inPass("InPass123")
			.doNo("DO123")
			.validity(LocalDate.now())
			.doDate(LocalDate.now())
			.transporter("Transporter A")
			.trailerNo("Trailer123")
			.driverName("Driver A")
			.driverContact("1234567890")
			.time(LocalTime.now())
			.movement("Movement A")
			.destuffArea("Area A")
			.shipperName("Shipper A")
			.remark("Remark A")
			.offHireParty("Party A")
			.acceptanceNo("Acceptance123")
			.billing(BigDecimal.valueOf(100000.00))
			.dppLimit(BigDecimal.valueOf(100000.00))
			.prevOnHireDt(LocalDate.now())
			.prevOnHireLoc("Location A")
				.containerDTOList(containerDTOList)
			.build();
	}

	@Test
	void testSaveGateIn_Success() {

		Container container = new Container();
		container.setContainerId("C123");

		when(containerRepository.findByContainerId(anyString())).thenReturn(Optional.of(container));

		gateInService.saveGateIn(gateInDTO);

		verify(gateInRepository, times(1)).save(any(GateIn.class));
	}

}
