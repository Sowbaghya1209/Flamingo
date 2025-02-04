package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.ConstructionSize;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConstructionSizeRepository extends JpaRepository<ConstructionSize, Long> {

	Optional<ConstructionSize> findBySize(String size);

}
