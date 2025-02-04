package ai.bzanalytics.logistics.flamingo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetails {

	private String firstName;

	private String lastName;

	private String role;

	private String department;

}