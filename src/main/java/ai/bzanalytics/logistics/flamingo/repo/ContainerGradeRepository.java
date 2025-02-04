package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.ContainerGrade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContainerGradeRepository extends JpaRepository<ContainerGrade, Long> {

	Optional<ContainerGrade> findByContainerGrade(String containerGrade);

}