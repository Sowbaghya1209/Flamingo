package ai.bzanalytics.logistics.flamingo.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class BookingMasterDTO {

	private String customer;

	private String bookingNo;

	private LocalDate date;

	private String instructions;

	private String dischPort;

	private String cargo;

	private String shipper;

	private String temperature;

	private String vessel;

	private String voyage;

	private List<ContainerDetailDTO> containerDetails;

}