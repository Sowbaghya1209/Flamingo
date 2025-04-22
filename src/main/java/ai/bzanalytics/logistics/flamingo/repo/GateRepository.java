package ai.bzanalytics.logistics.flamingo.repo;


import ai.bzanalytics.logistics.flamingo.model.Gate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GateRepository extends JpaRepository<Gate, Long> {
}