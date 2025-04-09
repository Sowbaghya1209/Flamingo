package ai.bzanalytics.logistics.flamingo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GateOutDTO {
	private Long id;
	private List<ContainerDTO> containerDTOList;

	private String vesselName;

	private String voyageNumber;

	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate gateOutDate;

	private String stuffing;

	private String temp;

	private String status;

	private String outPass;

	private String bookingNo;

	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate doValidity;

	private String shipperReleaseNo;

	private String transporter;

	private String trailerNo;

	private String driverName;

	private String driverContact;

	private LocalTime outTime;

	private String movement;

	private String remark;

	private String leasingReleaseNo;

	private String onHireCustomer;

}
