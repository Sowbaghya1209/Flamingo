package ai.bzanalytics.logistics.flamingo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContainerDTO {

	private Long id;

	private String containerId;

	private String vendorName;

	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate manufacturedDate;

	private String cscDetail;

	private String size;

	private String constructionMaterial;

	private String status;

	private String damageType;

	private String grade;

	private String suitableCargo;

	private Double grossWeight;

	private Double tireWeight;

	private String cha;

}