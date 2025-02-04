package ai.bzanalytics.logistics.flamingo.dto;

import lombok.Data;

@Data
public class BillingInfoDTO {

	private String cardNo;

	private boolean addBillingInfoNow;

	private String expirationMonth;

	private String expirationYear;

	private String securityCode;

	private String cardHolderName;

	private String hasPan;

	private String panNo;

	private boolean useCurrentBillingAddress;

	private String newBillingCountry;

	private String newBillingAddressLine1;

	private String newBillingAddressLine2;

	private String newBillingCity;

	private String newBillingState;

	private String newBillingPostalCode;

	private String billingCountry;

}
