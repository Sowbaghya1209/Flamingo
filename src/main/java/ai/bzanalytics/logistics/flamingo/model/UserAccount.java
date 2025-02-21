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

	private String firstName;

	private String lastName;

	private String department;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "status_id", referencedColumnName = "id")
	private Status status;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "organization_id", referencedColumnName = "id")
	private OrganizationDetails organizationDetails;

	@OneToOne
	@JoinColumn(name = "role_id", referencedColumnName = "id")
	private RolePermission role;

}