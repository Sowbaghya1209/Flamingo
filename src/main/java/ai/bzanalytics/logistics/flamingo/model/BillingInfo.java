package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class BillingInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String billingCountry;

	private String cardNumber;

	private String cardExpiryMonth;

	private String cardExpiryYear;

	private String cardCVV;

	private String cardHolderName;

	private String panNo;

}
