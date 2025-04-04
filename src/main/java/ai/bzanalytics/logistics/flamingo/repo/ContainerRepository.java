package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContainerRepository extends JpaRepository<Container, Long> {

	Optional<Container> findByContainerId(String id);

	List<Container> findAllByGrade(ContainerGrade grade);

	List<Container> findAllByDamageType(ContainerDamageType containerDamageType);

	List<Container> findByConstructionMaterial(ConstructionMaterials material);

	List<Container> findBySize(ConstructionSize size);

	List<Container> findByStatus(ContainerStatus status);

	@Query("SELECT c FROM Container c WHERE LOWER(c.containerId) LIKE LOWER(CONCAT('%', :searchQuery, '%'))")
	List<Container> findByContainerIdLikeSubstring(@Param("searchQuery") String searchQuery);
}

