package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.BookingMaster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookingMasterRepository extends JpaRepository<BookingMaster, Long> {

	Optional<BookingMaster> findByBookingNo(String bookingNo);

}