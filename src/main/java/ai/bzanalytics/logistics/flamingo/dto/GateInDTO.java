package ai.bzanalytics.logistics.flamingo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.aspectj.bridge.IMessage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class GateInDTO {

	private String vesselName;

	private String voyageNumber;

	@NonNull
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate gateInDate;

	private String consignee;

	@NonNull
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate blDate;

	private String cargo1;

	private String remark1;

	private String cargo2;

	private String remark2;

	private String inPass;

	private String doNo;

	@NonNull
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate validity;

	@NonNull
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate doDate;

	private String transporter;

	private String trailerNo;

	private String driverName;

	private String driverContact;

	@NonNull
	private LocalTime time;

	private String movement;

	private String destuffArea;

	private String shipperName;

	private String remark;

	private String offHireParty;

	private String acceptanceNo;

	@NonNull
	private BigDecimal billing;

	@NonNull
	private BigDecimal dppLimit;

	@NonNull
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate prevOnHireDt;

	private String prevOnHireLoc;

	private ContainerDTO containerDTO;

}