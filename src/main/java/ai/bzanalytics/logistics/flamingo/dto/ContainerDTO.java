package ai.bzanalytics.logistics.flamingo.dto;

import ai.bzanalytics.logistics.flamingo.model.Container;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContainerDTO {

	private String containerId;

	private String vendorName;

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