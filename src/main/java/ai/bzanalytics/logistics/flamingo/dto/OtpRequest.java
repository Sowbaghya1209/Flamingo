package ai.bzanalytics.logistics.flamingo.dto;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

@Data
public class OtpRequest {

	private UUID userId;

	private String otp;

}
