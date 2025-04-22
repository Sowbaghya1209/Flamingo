package ai.bzanalytics.logistics.flamingo.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GateDTO {

    private Long id;

    private String vesselName;
    private String voyageNumber;

    private LocalDate gateInDate;
    private LocalDate gateOutDate;

    private LocalTime time;
    private LocalTime outTime;

    private String movement;

    private String transporter;
    private String trailerNo;
    private String driverName;
    private String driverContact;

    private List<ContainerDTO> containerDTOList;

    private String consignee;
    private LocalDate blDate;
    private String cargo1;
    private String remark1;
    private String cargo2;
    private String remark2;

    private String inPass;
    private String doNo;
    private LocalDate doDate;

    private LocalDate validity;

    private String destuffArea;
    private String shipperName;
    private String offHireParty;
    private String acceptanceNo;

    private BigDecimal billing;
    private BigDecimal dppLimit;

    private LocalDate prevOnHireDt;
    private String prevOnHireLoc;

    private String stuffing;
    private String temp;
    private String status;

    private String outPass;
    private String bookingNo;
    private LocalDate doValidity;
    private String shipperReleaseNo;
    private String leasingReleaseNo;
    private String onHireCustomer;

    private String remark;
}
