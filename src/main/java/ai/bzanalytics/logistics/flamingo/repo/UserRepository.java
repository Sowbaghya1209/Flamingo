package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.UserAccount;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserAccount, Long> {

	boolean existsByEmail(String email);

	Optional <UserAccount> findByUserId(UUID userId);

	public Optional<UserAccount> findByEmail(String email);

	public UserAccount findByPassword(String password);

	public UserAccount findByEmailAndPassword(String email, String password);

}
