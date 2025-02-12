package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.Container;
import ai.bzanalytics.logistics.flamingo.model.ContainerDamageType;
import ai.bzanalytics.logistics.flamingo.model.ContainerGrade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContainerRepository extends JpaRepository<Container, Long> {

	Optional<Container> findByContainerId(String id);

	List<Container> findAllByGrade(ContainerGrade grade);

	List<Container> findAllByDamageType(ContainerDamageType containerDamageType);

}
