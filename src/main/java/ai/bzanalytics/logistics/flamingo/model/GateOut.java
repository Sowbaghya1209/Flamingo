package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GateOut {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; // Primary key for GateOut

	@ManyToOne
	@JoinColumn(name = "container_id", referencedColumnName = "containerId")
	private Container container;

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
