package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.ContainerDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContainerDetailsRepository extends JpaRepository<ContainerDetail, Long> {

}