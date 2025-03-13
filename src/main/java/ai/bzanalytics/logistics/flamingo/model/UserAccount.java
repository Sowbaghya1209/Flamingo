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

	@ManyToOne
	@JoinColumn(name = "status_id")
	private Status status;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "organization_id", referencedColumnName = "id")
	private OrganizationDetails organizationDetails;

	@ManyToOne
	@JoinColumn(name = "role_id")
	private RolePermission role;

}