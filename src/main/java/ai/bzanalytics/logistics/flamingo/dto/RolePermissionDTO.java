package ai.bzanalytics.logistics.flamingo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RolePermissionDTO {

	private Long id;

	private String roleName;

	private boolean hasDashboardAccess;

	private boolean hasReportsAccess;

	private boolean hasBillingAccess;

	private boolean hasUserManagementAccess;

	private boolean hasSettingsAccess;

	private boolean hasSupportAccess;

}