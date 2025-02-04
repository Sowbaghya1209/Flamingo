package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.ContainerDamageType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContainerDamageTypeRepository extends JpaRepository<ContainerDamageType, Long> {

	Optional<ContainerDamageType> findByDamageType(String damageType);

}