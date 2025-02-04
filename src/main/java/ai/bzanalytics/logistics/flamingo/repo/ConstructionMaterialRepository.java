package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.ConstructionMaterials;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConstructionMaterialRepository extends JpaRepository<ConstructionMaterials, Long> {

	Optional<ConstructionMaterials> findByMaterial(String constructionMaterial);

}
