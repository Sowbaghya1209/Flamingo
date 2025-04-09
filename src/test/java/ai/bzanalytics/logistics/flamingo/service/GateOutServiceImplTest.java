package ai.bzanalytics.logistics.flamingo.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import ai.bzanalytics.logistics.flamingo.dto.ContainerDTO;
import ai.bzanalytics.logistics.flamingo.dto.GateOutDTO;
import ai.bzanalytics.logistics.flamingo.exceptions.NotFoundException;
import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.GateOut;
import ai.bzanalytics.logistics.flamingo.repo.ContainerRepository;
import ai.bzanalytics.logistics.flamingo.repo.GateOutRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class GateOutServiceImplTest {

	@Mock
	private ContainerRepository containerRepository;

	@Mock
	private GateOutRepository gateOutRepository;

	@InjectMocks
	private GateOutServiceImpl gateOutService;

	private GateOutDTO gateOutDTO;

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


		gateOutDTO = GateOutDTO.builder()
			.vesselName("Vessel123")
			.voyageNumber("V123")
			.gateOutDate(LocalDate.now())
			.stuffing("Stuffing1")
			.temp("Temp1")
			.status("Status1")
			.outPass("OutPass1")
			.bookingNo("BookingNo1")
			.doValidity(LocalDate.now())
			.shipperReleaseNo("ShipperRelease1")
			.transporter("Transporter1")
			.trailerNo("Trailer123")
			.driverName("Driver A")
			.driverContact("1234567890")
			.outTime(LocalTime.now())
			.movement("Movement A")
			.remark("Remark A")
			.leasingReleaseNo("LeasingRelease1")
			.onHireCustomer("Customer A").containerDTOList(containerDTOList)
			.build();
	}

	@Test
	void testSaveGateOutData_Success() {
		Container container = new Container();
		container.setContainerId("C123");

		when(containerRepository.findByContainerId(anyString())).thenReturn(Optional.of(container));

		String result = gateOutService.saveGateOutData(gateOutDTO);

		verify(gateOutRepository, times(1)).save(any(GateOut.class));
		assertEquals("GateOut data saved successfully!", result);
	}

	@Test
	void testSaveGateOutData_ContainerNotFound() {
		when(containerRepository.findByContainerId(anyString())).thenReturn(Optional.empty());


		assertThrows(NotFoundException.class, () -> {
			gateOutService.saveGateOutData(gateOutDTO);
		});

	}

}
