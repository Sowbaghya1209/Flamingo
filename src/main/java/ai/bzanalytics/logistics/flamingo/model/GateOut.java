package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GateOut {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "gate_out_id")
	private List<Container> containerList;

	private String vesselName;

	private String voyageNumber;

	private LocalDate gateOutDate;

	private String stuffing;

	private String temp;

	private String status;

	private String outPass;

	private String bookingNo;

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
