package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class OrganizationDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String GSTIN;

	private String companyName;

	private String companyEmail;

	private String companyPhNo;

	private String address;

	private String addressLine1;

	private String addressLine2;

	private String city;

	private String state;

	private String postalCode;

	private String country;

	// Mapping BillingInfo
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "billing_info_id", referencedColumnName = "id")
	private BillingInfo billingInfo;

	// Mapping BillingAddressInfo
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "billing_address_info_id", referencedColumnName = "id")
	private BillingAddressInfo billingAddressInfo;


}