package ai.bzanalytics.logistics.flamingo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

@Data
public class SignUp {

	private UUID userId;

	private String email;

	private String password;

	private String confirmPassword;

}
