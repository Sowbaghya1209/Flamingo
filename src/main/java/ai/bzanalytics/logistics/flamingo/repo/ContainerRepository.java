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


		@Query("SELECT COUNT(c) FROM Container c")
		long getTotalContainers();

		@Query("SELECT c FROM Container c WHERE c.id NOT IN (SELECT cont.id FROM Gate g JOIN g.containerList cont)")
		List<Container> findAvailableContainers();

		@Query("SELECT DISTINCT cont FROM Gate g JOIN g.containerList cont")
		List<Container> findInTransitContainers();
	}



