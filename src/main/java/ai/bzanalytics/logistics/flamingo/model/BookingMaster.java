package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BookingMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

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

	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "booking_master_id")
	private List<ContainerDetail> containerDetails;

}