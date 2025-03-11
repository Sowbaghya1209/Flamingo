package ai.bzanalytics.logistics.flamingo.seeder;

import ai.bzanalytics.logistics.flamingo.model.RolePermission;
import ai.bzanalytics.logistics.flamingo.repo.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class RolePermissionDataLoader {

    private final RoleRepository rolePermissionRepository;

    @PostConstruct
    public void init() {
        if (rolePermissionRepository.count() == 0) {
            RolePermission adminRole = RolePermission.builder()
                    .roleName("Admin")
                    .hasDashboardAccess(true)
                    .hasReportsAccess(true)
                    .hasBillingAccess(true)
                    .hasUserManagementAccess(true)
                    .hasSettingsAccess(true)
                    .hasSupportAccess(true)
                    .build();

            RolePermission managerRole = RolePermission.builder()
                    .roleName("Viewer")
                    .hasDashboardAccess(true)
                    .hasReportsAccess(true)
                    .hasBillingAccess(true)
                    .hasUserManagementAccess(true)
                    .hasSettingsAccess(false)
                    .hasSupportAccess(true)
                    .build();

            RolePermission userRole = RolePermission.builder()
                    .roleName("User")
                    .hasDashboardAccess(true)
                    .hasReportsAccess(false)
                    .hasBillingAccess(false)
                    .hasUserManagementAccess(false)
                    .hasSettingsAccess(false)
                    .hasSupportAccess(true)
                    .build();

            RolePermission guestRole = RolePermission.builder()
                    .roleName("Guest")
                    .hasDashboardAccess(false)
                    .hasReportsAccess(false)
                    .hasBillingAccess(false)
                    .hasUserManagementAccess(false)
                    .hasSettingsAccess(false)
                    .hasSupportAccess(false)
                    .build();
            rolePermissionRepository.saveAll(Arrays.asList(adminRole, managerRole, userRole, guestRole));

            System.out.println("Role permissions have been seeded.");
        } else {
            System.out.println("Role permissions are already seeded.");
        }
    }
}
