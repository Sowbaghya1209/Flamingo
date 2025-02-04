package ai.bzanalytics.logistics.flamingo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrganizationDetailsDTO {

	private String GSTIN;

	private String companyName;

	private String companyEmail;

	private String companyPhNo;

	private String country;

	private String addressLine1;

	private String addressLine2;

	private String city;

	private String postalCode;

	private String state;

}
