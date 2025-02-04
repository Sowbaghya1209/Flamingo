package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAccount {

	@Id
	@GeneratedValue
	@Column(unique = true, nullable = false)
	private UUID userId;

	@Column(unique = true)
	private String email;

	@Column(nullable = false)
	private String password;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "status_id", referencedColumnName = "id")
	private Status status;

	// Mapping UserInfo
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "user_info_id", referencedColumnName = "id")
	private UserInfo userInfo;

	// Mapping BillingInfo
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "billing_info_id", referencedColumnName = "id")
	private BillingInfo billingInfo;

	// Mapping BillingAddressInfo
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "billing_address_info_id", referencedColumnName = "id")
	private BillingAddressInfo billingAddressInfo;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "organization_id", referencedColumnName = "id")
	private OrganizationDetails organizationDetails;

}
