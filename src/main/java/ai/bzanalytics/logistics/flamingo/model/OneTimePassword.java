package ai.bzanalytics.logistics.flamingo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class OneTimePassword {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;

	private UUID userId;

	private String otp;

	private Timestamp registeredOn;

	private Boolean status;

}
