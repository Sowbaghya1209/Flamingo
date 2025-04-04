package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GateIn {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String vesselName;

	private String voyageNumber;

	@Column(name = "gate_in_date")
	private LocalDate gateInDate;

	private String consignee;

	@Column(name = "bl_date")
	private LocalDate blDate;

	private String cargo1;

	private String remark1;

	private String cargo2;

	private String remark2;

	@Column(name = "in_pass")
	private String inPass;

	@Column(name = "do_no")
	private String doNo;

	private LocalDate validity;

	@Column(name = "do_date")
	private LocalDate doDate;

	private String transporter;

	private String trailerNo;

	private String driverName;

	private String driverContact;

	private LocalTime time;

	private String movement;

	@Column(name = "destuff_area")
	private String destuffArea;

	@Column(name = "shipper_name")
	private String shipperName;

	private String remark;

	@Column(name = "off_hire_party")
	private String offHireParty;

	@Column(name = "acceptance_no")
	private String acceptanceNo;

	private BigDecimal billing;

	private BigDecimal dppLimit;

	@Column(name = "prev_on_hire_dt")
	private LocalDate prevOnHireDt;

	@Column(name = "prev_on_hire_loc")
	private String prevOnHireLoc;


	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "gate_in_id")
	private List<Container> containerList;

}
