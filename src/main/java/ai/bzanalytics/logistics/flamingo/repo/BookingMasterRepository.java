package ai.bzanalytics.logistics.flamingo.repo;

import ai.bzanalytics.logistics.flamingo.model.BookingMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookingMasterRepository extends JpaRepository<BookingMaster, Long> {

	Optional<BookingMaster> findByBookingNo(String bookingNo);
	@Query("SELECT b FROM BookingMaster b WHERE LOWER(b.bookingNo) LIKE LOWER(CONCAT('%', :searchQuery, '%'))")
	List<BookingMaster> findByBookingIdLikeSubstring(@Param("searchQuery") String searchQuery);

}