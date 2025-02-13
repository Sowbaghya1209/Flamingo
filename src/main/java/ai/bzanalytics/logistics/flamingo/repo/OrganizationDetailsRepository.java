package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.OrganizationDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface OrganizationDetailsRepository extends JpaRepository<OrganizationDetails, Long> {

	Optional<OrganizationDetails> findById(Long organizationId);


}