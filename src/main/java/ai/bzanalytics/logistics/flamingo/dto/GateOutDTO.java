package ai.bzanalytics.logistics.flamingo.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class GateOutDTO {

	private ContainerDTO containerDTO;

	private String vesselName;

	private String voyageNumber;

	private LocalDate gateOutDate;

	private String stuffing;

	private String temp;

	private String status;

	private String outPass;

	private String bookingNo;

	private String doValidity;

	private String shipperReleaseNo;

	private String transporter;

	private String trailerNo;

	private String driverName;

	private String driverContact;

	private String outTime;

	private String movement;

	private String remark;

	private String leasingReleaseNo;

	private String onHireCustomer;

}
