package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "gate")
public class Gate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vesselName;
    private String voyageNumber;

    @Column(name = "gate_in_date")
    private LocalDate gateInDate;

    @Column(name = "gate_out_date")
    private LocalDate gateOutDate;

    private LocalTime time;
    private LocalTime outTime;

    private String movement;

    private String transporter;
    private String trailerNo;
    private String driverName;
    private String driverContact;

    @ManyToMany
    @JoinTable(
            name = "gate_container",
            joinColumns = @JoinColumn(name = "gate_id"),
            inverseJoinColumns = @JoinColumn(name = "container_id")
    )
    private List<Container> containerList;

    private String consignee;
    private LocalDate blDate;
    private String cargo1;
    private String remark1;
    private String cargo2;
    private String remark2;

    @Column(name = "in_pass")
    private String inPass;

    @Column(name = "do_no")
    private String doNo;

    @Column(name = "do_date")
    private LocalDate doDate;

    private LocalDate validity;

    @Column(name = "destuff_area")
    private String destuffArea;

    @Column(name = "shipper_name")
    private String shipperName;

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

    private String stuffing;
    private String temp;
    private String status;

    @Column(name = "out_pass")
    private String outPass;

    private String bookingNo;
    private LocalDate doValidity;
    private String shipperReleaseNo;
    private String leasingReleaseNo;
    private String onHireCustomer;

    private String remark;
}

