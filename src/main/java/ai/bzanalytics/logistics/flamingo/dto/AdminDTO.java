package ai.bzanalytics.logistics.flamingo.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class AdminDTO {

	private UUID userId;

	private String firstName;

	private String lastName;

	private String email;

	private String role;

	private String dept;

}