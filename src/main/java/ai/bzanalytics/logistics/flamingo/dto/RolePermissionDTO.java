package ai.bzanalytics.logistics.flamingo.dto;

import lombok.Data;

@Data
public class RolePermissionDTO {

	private String roleName;

	private boolean hasDashboardAccess;

	private boolean hasReportsAccess;

	private boolean hasBillingAccess;

	private boolean hasUserManagementAccess;

	private boolean hasSettingsAccess;

	private boolean hasSupportAccess;

}