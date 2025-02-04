package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.ContainerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContainerStatusRepository extends JpaRepository<ContainerStatus, Long> {

	Optional<ContainerStatus> findByStatus(String status);

}
