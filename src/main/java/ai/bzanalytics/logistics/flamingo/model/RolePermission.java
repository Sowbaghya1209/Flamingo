package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class RolePermission {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String roleName;

	private boolean hasDashboardAccess;

	private boolean hasReportsAccess;

	private boolean hasBillingAccess;

	private boolean hasUserManagementAccess;

	private boolean hasSettingsAccess;

	private boolean hasSupportAccess;

}
