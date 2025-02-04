package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.ContainerMoveType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContainerMoveTypeRepository extends JpaRepository<ContainerMoveType, Long> {

	Optional<ContainerMoveType> findByMoveType(String moveType);

}